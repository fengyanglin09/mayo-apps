package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "Regulatory", schema = "dbo")
public class Regulatory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productUseId")
    private ProductUseDef productUse;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 100)
    @Column(name = "productLabel", length = 100)
    private String productLabel;

    @Lob
    @Column(name = "productUseDesc")
    private String productUseDesc;

    @Size(max = 50)
    @Column(name = "regStatus", length = 50)
    private String regStatus;

    @Lob
    @Column(name = "notes")
    private String notes;

    
    @ColumnDefault("0")
    @Column(name = "informedConsentNeeded", nullable = false)
    private Boolean informedConsentNeeded = false;

    
    @ColumnDefault("0")
    @Column(name = "informedConsentCompleted", nullable = false)
    private Boolean informedConsentCompleted = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CliaClassificationId")
    private CliaClassificationDef cliaClassification;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InstrumentClassificationId")
    private InstrumentClassificationDef instrumentClassification;

    @Column(name = "signatureDate1")
    private Instant signatureDate1;

    @Column(name = "signatureDate2")
    private Instant signatureDate2;

    @Column(name = "signatureUserId1")
    private Long signatureUserId1;

    @Column(name = "signatureUserId2")
    private Long signatureUserId2;

    @OneToMany(mappedBy = "regulatory")
    private Set<Request> requests = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
