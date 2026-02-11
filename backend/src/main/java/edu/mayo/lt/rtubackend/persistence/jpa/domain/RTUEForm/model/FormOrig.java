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
@Table(name = "FormOrig", schema = "dbo")
public class FormOrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requestOrigId")
    private RequestOrig requestOrig;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "preliminaryOrigId")
    private PreliminaryOrig preliminaryOrig;

    @Size(max = 30)
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 30)
    @Column(name = "trackingNumber", nullable = false, length = 30)
    private String trackingNumber;

    @Column(name = "submittedDt")
    private Instant submittedDt;

    @Column(name = "propSubDt")
    private Instant propSubDt;

    @Lob
    @Column(name = "testName")
    private String testName;

    @Size(max = 100)
    @Column(name = "productUse", length = 100)
    private String productUse;

    @Lob
    @Column(name = "productUseDesc")
    private String productUseDesc;

    @Lob
    @Column(name = "kitURL")
    private String kitURL;

    @ColumnDefault("0")
    @Column(name = "kitLinked", nullable = false)
    private Boolean kitLinked = false;

    @ColumnDefault("0")
    @Column(name = "kitAttached", nullable = false)
    private Boolean kitAttached = false;

    @ColumnDefault("0")
    @Column(name = "kitMailed", nullable = false)
    private Boolean kitMailed = false;

    @ColumnDefault("0")
    @Column(name = "haveSOP", nullable = false)
    private Boolean haveSOP = false;

    @Lob
    @Column(name = "sopURL")
    private String sopURL;

    @ColumnDefault("0")
    @Column(name = "sopLinked", nullable = false)
    private Boolean sopLinked = false;

    @ColumnDefault("0")
    @Column(name = "sopAttached", nullable = false)
    private Boolean sopAttached = false;

    @ColumnDefault("0")
    @Column(name = "sopMailed", nullable = false)
    private Boolean sopMailed = false;

    @Lob
    @Column(name = "analytes")
    private String analytes;

    @ColumnDefault("0")
    @Column(name = "thirdPartyRights", nullable = false)
    private Boolean thirdPartyRights = false;

    @Size(max = 500)
    @Column(name = "methodAssay", length = 500)
    private String methodAssay;

    @Size(max = 250)
    @Column(name = "diseaseCondition", length = 250)
    private String diseaseCondition;

    @Column(name = "haveKit", nullable = false)
    private Boolean haveKit = false;

    @Size(max = 30)
    @Column(name = "type", length = 30)
    private String type;

    @Lob
    @Column(name = "attachments")
    private String attachments;

    @Size(max = 10)
    @Column(name = "version", length = 10)
    private String version;

    @OneToMany(mappedBy = "formOrig")
    private Set<PersonOrig> personOrigs = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
