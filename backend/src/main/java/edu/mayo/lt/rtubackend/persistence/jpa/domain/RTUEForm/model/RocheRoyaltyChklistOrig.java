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
@Table(name = "Roche_Royalty_Chklist_Orig", schema = "dbo")
public class RocheRoyaltyChklistOrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "requestOrigId", nullable = false)
    private RequestOrig requestOrig;

    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rocheRoyaltyDefId", nullable = false)
    private RocheRoyaltyDef rocheRoyaltyDef;

    @Lob
    @Column(name = "\"value\"")
    private String value;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
