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
@Table(name = "PCROrig", schema = "dbo")
public class PCROrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;


    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;


    @ColumnDefault("0")
    @Column(name = "reverseTransPCRType", nullable = false)
    private Boolean reverseTransPCRType = false;


    @ColumnDefault("0")
    @Column(name = "realtimePCRType", nullable = false)
    private Boolean realtimePCRType = false;

    @ColumnDefault("0")
    @Column(name = "quanPCRType", nullable = false)
    private Boolean quanPCRType = false;

    @ColumnDefault("0")
    @Column(name = "fretPCRType", nullable = false)
    private Boolean fretPCRType = false;

    @ColumnDefault("0")
    @Column(name = "nestedPCRType", nullable = false)
    private Boolean nestedPCRType = false;

    @ColumnDefault("0")
    @Column(name = "hotstartPCRType", nullable = false)
    private Boolean hotstartPCRType = false;

    @Size(max = 10)
    @ColumnDefault("'0'")
    @Column(name = "enzyme", nullable = false, length = 10)
    private String enzyme;

    @Size(max = 255)
    @Column(name = "otherEnzyme")
    private String otherEnzyme;

    @ColumnDefault("0")
    @Column(name = "unconNucleotidesST", nullable = false)
    private Boolean unconNucleotidesST = false;

    @ColumnDefault("0")
    @Column(name = "ungST", nullable = false)
    private Boolean ungST = false;

    @ColumnDefault("0")
    @Column(name = "detectingRsltsST", nullable = false)
    private Boolean detectingRsltsST = false;

    @ColumnDefault("0")
    @Column(name = "antiCoagulantST", nullable = false)
    private Boolean antiCoagulantST = false;

    @ColumnDefault("0")
    @Column(name = "masterMixStorageST", nullable = false)
    private Boolean masterMixStorageST = false;

    @ColumnDefault("0")
    @Column(name = "relLabeledProbeST", nullable = false)
    private Boolean relLabeledProbeST = false;

    @ColumnDefault("0")
    @Column(name = "nucleicAcidsST", nullable = false)
    private Boolean nucleicAcidsST = false;

    @ColumnDefault("0")
    @Column(name = "doesNotApplyST", nullable = false)
    private Boolean doesNotApplyST = false;

    @ColumnDefault("0")
    @Column(name = "otherST", nullable = false)
    private Boolean otherST = false;

    @Size(max = 255)
    @Column(name = "otherSpecTech")
    private String otherSpecTech;

    @ColumnDefault("0")
    @Column(name = "hlaTypingMC", nullable = false)
    private Boolean hlaTypingMC = false;

    @ColumnDefault("0")
    @Column(name = "psaMC", nullable = false)
    private Boolean psaMC = false;

    @ColumnDefault("0")
    @Column(name = "carcinomaMetaMC", nullable = false)
    private Boolean carcinomaMetaMC = false;

    @ColumnDefault("0")
    @Column(name = "dectResidualDisMC", nullable = false)
    private Boolean dectResidualDisMC = false;

    @ColumnDefault("0")
    @Column(name = "dectHtertMC", nullable = false)
    private Boolean dectHtertMC = false;

    @ColumnDefault("0")
    @Column(name = "genoTcfMC", nullable = false)
    private Boolean genoTcfMC = false;

    @ColumnDefault("0")
    @Column(name = "dectGlycophorinMC", nullable = false)
    private Boolean dectGlycophorinMC = false;

    @ColumnDefault("0")
    @Column(name = "measProteinTyrosineMC", nullable = false)
    private Boolean measProteinTyrosineMC = false;

    @ColumnDefault("0")
    @Column(name = "otherOrganismsMC", nullable = false)
    private Boolean otherOrganismsMC = false;

    @ColumnDefault("0")
    @Column(name = "doesNotApplyMC", nullable = false)
    private Boolean doesNotApplyMC = false;

    @Size(max = 255)
    @Column(name = "OtherMisc")
    private String otherMisc;

    @ColumnDefault("0")
    @Column(name = "doesNotApplyPCR", nullable = false)
    private Boolean doesNotApplyPCR = false;

    @OneToMany(mappedBy = "pcrOrig")
    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
