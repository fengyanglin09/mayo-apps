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
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "reverseTransPCRType", nullable = false)
    private Boolean reverseTransPCRType = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "realtimePCRType", nullable = false)
    private Boolean realtimePCRType = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "quanPCRType", nullable = false)
    private Boolean quanPCRType = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "fretPCRType", nullable = false)
    private Boolean fretPCRType = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "nestedPCRType", nullable = false)
    private Boolean nestedPCRType = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "hotstartPCRType", nullable = false)
    private Boolean hotstartPCRType = false;

    @Size(max = 10)
    @NotNull
    @ColumnDefault("'0'")
    @Column(name = "enzyme", nullable = false, length = 10)
    private String enzyme;

    @Size(max = 255)
    @Column(name = "otherEnzyme")
    private String otherEnzyme;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "unconNucleotidesST", nullable = false)
    private Boolean unconNucleotidesST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "ungST", nullable = false)
    private Boolean ungST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "detectingRsltsST", nullable = false)
    private Boolean detectingRsltsST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "antiCoagulantST", nullable = false)
    private Boolean antiCoagulantST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "masterMixStorageST", nullable = false)
    private Boolean masterMixStorageST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "relLabeledProbeST", nullable = false)
    private Boolean relLabeledProbeST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "nucleicAcidsST", nullable = false)
    private Boolean nucleicAcidsST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "doesNotApplyST", nullable = false)
    private Boolean doesNotApplyST = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "otherST", nullable = false)
    private Boolean otherST = false;

    @Size(max = 255)
    @Column(name = "otherSpecTech")
    private String otherSpecTech;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "hlaTypingMC", nullable = false)
    private Boolean hlaTypingMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "psaMC", nullable = false)
    private Boolean psaMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "carcinomaMetaMC", nullable = false)
    private Boolean carcinomaMetaMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "dectResidualDisMC", nullable = false)
    private Boolean dectResidualDisMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "dectHtertMC", nullable = false)
    private Boolean dectHtertMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "genoTcfMC", nullable = false)
    private Boolean genoTcfMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "dectGlycophorinMC", nullable = false)
    private Boolean dectGlycophorinMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "measProteinTyrosineMC", nullable = false)
    private Boolean measProteinTyrosineMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "otherOrganismsMC", nullable = false)
    private Boolean otherOrganismsMC = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "doesNotApplyMC", nullable = false)
    private Boolean doesNotApplyMC = false;

    @Size(max = 255)
    @Column(name = "OtherMisc")
    private String otherMisc;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "doesNotApplyPCR", nullable = false)
    private Boolean doesNotApplyPCR = false;

    @OneToMany(mappedBy = "pcrOrig")
    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

}
