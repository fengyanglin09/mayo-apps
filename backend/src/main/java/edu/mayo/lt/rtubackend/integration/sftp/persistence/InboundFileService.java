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
    public InboundFileEntity tryStartProcessing(
            String originalName,
            String processingName,
            String remoteProcessingPath,
            String claimedBy
    ) {
        InboundFileEntity e = new InboundFileEntity();
        e.setStatus(InboundStatus.PROCESSING);
        e.setAttempts(1);
        e.setOriginalName(originalName);
        e.setProcessingName(processingName);
        e.setRemoteProcessingPath(remoteProcessingPath);
        e.setClaimedBy(claimedBy);
        e.setClaimedAt(Instant.now());

        return repo.save(e);

//        try {
//            repo.saveAndFlush(e); // flush now so unique constraint triggers immediately
//            return true;
//        } catch (DataIntegrityViolationException dup) {
//            return false;
//        }
    }

    @Transactional
    public void markDone(String processingFileName) {
        repo.findByProcessingNameIgnoreCase(processingFileName).ifPresent(e -> {
            e.setStatus(InboundStatus.DONE);
            e.setProcessedAt(Instant.now());
            repo.save(e);
        });
    }

    @Transactional
    public void markFailed(String processingFileName, String errorMessage) {
        repo.findByProcessingNameIgnoreCase(processingFileName).ifPresent(e -> {
            e.setStatus(InboundStatus.FAILED);
            e.setProcessedAt(Instant.now());
            e.setLastError(errorMessage);
            e.setAttempts(e.getAttempts() + 1);
            repo.save(e);
        });
    }
}
