package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "Roche_Royalty_Chklist", schema = "dbo")
public class RocheRoyaltyChklist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requestid")
    private Request requestid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rocheRoyaltyDefid")
    private RocheRoyaltyDef rocheRoyaltyDefid;

    @Lob
    @Column(name = "textValue")
    private String textValue;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
