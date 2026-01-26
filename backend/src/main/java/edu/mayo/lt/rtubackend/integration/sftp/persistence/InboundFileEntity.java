package edu.mayo.lt.rtubackend.integration.sftp.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.Instant;


@Getter
@Setter
@Accessors(chain = true)
@Entity
@Table(
        name = "inbound_file",
        uniqueConstraints = @UniqueConstraint(name = "ux_inbound_file_sha256", columnNames = "sha256")
)
public class InboundFileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="sha256", nullable=false, length=64)
    private String sha256;

    @Enumerated(EnumType.STRING)
    @Column(name="status", nullable=false, length=20)
    private InboundStatus status;

    @Column(name="attempts", nullable=false)
    private int attempts;

    @Column(name="original_name", length=512)
    private String originalName;

    @Column(name="processing_name", length=1024)
    private String processingName;

    @Column(name="remote_processing_path", length=2048)
    private String remoteProcessingPath;

    @Column(name="claimed_by", length=256)
    private String claimedBy;

    @Column(name="claimed_at")
    private Instant claimedAt;

    @Column(name="processed_at")
    private Instant processedAt;

    @Lob
    @Column(name="last_error")
    private String lastError;

    @Column(name="created_at", nullable=false)
    private Instant createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) createdAt = Instant.now();
    }

}
