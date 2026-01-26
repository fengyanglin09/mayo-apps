package edu.mayo.lt.rtubackend.integration.sftp.persistence;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class InboundFileService {

    private final InboundFileRepository repo;

    public InboundFileService(InboundFileRepository repo) {
        this.repo = repo;
    }

    /**
     * Returns true iff this sha256 was not seen before and we successfully
     * created a PROCESSING row (idempotency gate).
     */
    @Transactional
    public boolean tryStartProcessing(
            String sha256,
            String originalName,
            String processingName,
            String remoteProcessingPath,
            String claimedBy
    ) {
        InboundFileEntity e = new InboundFileEntity();
        e.setSha256(sha256);
        e.setStatus(InboundStatus.PROCESSING);
        e.setAttempts(1);
        e.setOriginalName(originalName);
        e.setProcessingName(processingName);
        e.setRemoteProcessingPath(remoteProcessingPath);
        e.setClaimedBy(claimedBy);
        e.setClaimedAt(Instant.now());

        try {
            repo.saveAndFlush(e); // flush now so unique constraint triggers immediately
            return true;
        } catch (DataIntegrityViolationException dup) {
            return false;
        }
    }

    @Transactional
    public void markDone(String sha256) {
        repo.findBySha256(sha256).ifPresent(e -> {
            e.setStatus(InboundStatus.DONE);
            e.setProcessedAt(Instant.now());
            repo.save(e);
        });
    }

    @Transactional
    public void markFailed(String sha256, String errorMessage) {
        repo.findBySha256(sha256).ifPresent(e -> {
            e.setStatus(InboundStatus.FAILED);
            e.setProcessedAt(Instant.now());
            e.setLastError(errorMessage);
            e.setAttempts(e.getAttempts() + 1);
            repo.save(e);
        });
    }
}
