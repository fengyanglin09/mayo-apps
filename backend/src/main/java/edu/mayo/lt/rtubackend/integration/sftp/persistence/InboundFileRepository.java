package edu.mayo.lt.rtubackend.integration.sftp.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InboundFileRepository extends JpaRepository<InboundFileEntity, Long> {
    Optional<InboundFileEntity> findBySha256(String sha256);
    boolean existsBySha256(String sha256);
}
