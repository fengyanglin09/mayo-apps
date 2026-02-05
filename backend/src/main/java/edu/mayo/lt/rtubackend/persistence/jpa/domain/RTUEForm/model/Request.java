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
@Table(name = "Request", schema = "dbo")
public class Request {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pcrId")
    private Pcr pcr;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialRequestId")
    private SpecialRequest specialRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "regulatoryId")
    private Regulatory regulatory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assayId")
    private Assay assay;

    @Size(max = 30)
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 10)
    @Column(name = "testCode", length = 10)
    private String testCode;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "modstoExistingTest", nullable = false)
    private Boolean modstoExistingTest = false;

    @Lob
    @Column(name = "modDesc")
    private String modDesc;

    @Column(name = "propGoliveDt")
    private Instant propGoliveDt;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "sentOutsideMayo", nullable = false)
    private Boolean sentOutsideMayo = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "offeredToExClients", nullable = false)
    private Boolean offeredToExClients = false;

    @Lob
    @Column(name = "techPlatform")
    private String techPlatform;

    @Size(max = 255)
    @Column(name = "profTestingPlan")
    private String profTestingPlan;

    @Lob
    @Column(name = "diseaseClinApps")
    private String diseaseClinApps;

    @Lob
    @Column(name = "samplePrep")
    private String samplePrep;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "luminexPlatform", nullable = false)
    private Boolean luminexPlatform = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "pcrBasedTest", nullable = false)
    private Boolean pcrBasedTest = false;

    @Lob
    @Column(name = "interpretations")
    private String interpretations;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "screeningTest", nullable = false)
    private Boolean screeningTest = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "reflexTest", nullable = false)
    private Boolean reflexTest = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "partOfPanel", nullable = false)
    private Boolean partOfPanel = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "notApplicable", nullable = false)
    private Boolean notApplicable = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "validationIP", nullable = false)
    private Boolean validationIP = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "prelimFormSubmitted", nullable = false)
    private Boolean prelimFormSubmitted = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "specialRTURequest", nullable = false)
    private Boolean specialRTURequest = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "mlpaBasedTest", nullable = false)
    private Boolean mlpaBasedTest = false;

    @Column(name = "regulatoryDueDt")
    private Instant regulatoryDueDt;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "rtuUpdate", nullable = false)
    private Boolean rtuUpdate = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "regulatoryClassification", nullable = false)
    private Boolean regulatoryClassification = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "prioritization", nullable = false)
    private Boolean prioritization = false;

    @Lob
    @Column(name = "prioritizationDesc")
    private String prioritizationDesc;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "applyRocheRoyalty", nullable = false)
    private Boolean applyRocheRoyalty = false;

    @Lob
    @Column(name = "RocheRoyaltyNotes")
    private String rocheRoyaltyNotes;

    @Column(name = "prcBasedTest2")
    private Character prcBasedTest2;

    @NotNull
    @Column(name = "listITReq", nullable = false)
    private Boolean listITReq = false;

    @NotNull
    @Column(name = "sharedIDTest", nullable = false)
    private Boolean sharedIDTest = false;

    @Size(max = 50)
    @Column(name = "reportingName", length = 50)
    private String reportingName;

    @Size(max = 50)
    @Column(name = "testID", length = 50)
    private String testID;

    @Size(max = 50)
    @Column(name = "publishedName", length = 50)
    private String publishedName;

    @Size(max = 50)
    @Column(name = "secondTestID", length = 50)
    private String secondTestID;

    @Size(max = 50)
    @Column(name = "originalLocation", length = 50)
    private String originalLocation;

    @Size(max = 50)
    @Column(name = "otherLocation", length = 50)
    private String otherLocation;

    @NotNull
    @Column(name = "testModifications", nullable = false)
    private Boolean testModifications = false;

    @Size(max = 1000)
    @Column(name = "modifications", length = 1000)
    private String modifications;

    @NotNull
    @Column(name = "referenceLab", nullable = false)
    private Boolean referenceLab = false;

    @Size(max = 500)
    @Column(name = "referenceLabDes", length = 500)
    private String referenceLabDes;

    @NotNull
    @Column(name = "dlmp", nullable = false)
    private Boolean dlmp = false;

    @Size(max = 1000)
    @Column(name = "annualVolume", length = 1000)
    private String annualVolume;

    @NotNull
    @Column(name = "nppaaml", nullable = false)
    private Boolean nppaaml = false;

    @NotNull
    @Column(name = "fdaApproved", nullable = false)
    private Character fdaApproved;

    @NotNull
    @Column(name = "fdaInstruction", nullable = false)
    private Boolean fdaInstruction = false;

    @Size(max = 1000)
    @Column(name = "instructionModification", length = 1000)
    private String instructionModification;

    @NotNull
    @Column(name = "panelTest", nullable = false)
    private Boolean panelTest = false;

    @Size(max = 1000)
    @Column(name = "panelTestDetails", length = 1000)
    private String panelTestDetails;

    @Size(max = 50)
    @Column(name = "currentReportingName", length = 50)
    private String currentReportingName;

    @Size(max = 50)
    @Column(name = "currentTestID", length = 50)
    private String currentTestID;

    @Size(max = 50)
    @Column(name = "currentPublishedName", length = 50)
    private String currentPublishedName;

    @Size(max = 50)
    @Column(name = "currentSecondTestID", length = 50)
    private String currentSecondTestID;

    @Size(max = 1000)
    @Column(name = "additionalChanges", length = 1000)
    private String additionalChanges;

    @NotNull
    @Column(name = "labDevTest", nullable = false)
    private Boolean labDevTest = false;

    @Size(max = 100)
    @Column(name = "preTrackingNumber", length = 100)
    private String preTrackingNumber;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "inventionDisclosure", nullable = false)
    private Boolean inventionDisclosure = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "platformsId")
    private Platform platforms;

    @Column(name = "reagentsAvailability")
    private Character reagentsAvailability;

    @Column(name = "reagentInAlreadyImplementedTest")
    private Character reagentInAlreadyImplementedTest;

    @Lob
    @Column(name = "reagentsList")
    private String reagentsList;

    @Lob
    @Column(name = "reagentsDesc")
    private String reagentsDesc;

    @Lob
    @Column(name = "existingRtuNbr")
    private String existingRtuNbr;

    @Size(max = 1000)
    @Column(name = "fdaApprovedKitInsert", length = 1000)
    private String fdaApprovedKitInsert;

    @Size(max = 1000)
    @Column(name = "termAndAbbrev", length = 1000)
    private String termAndAbbrev;

    @Size(max = 1000)
    @Column(name = "specimenType", length = 1000)
    private String specimenType;

    @Size(max = 1000)
    @Column(name = "systemPlatform", length = 1000)
    private String systemPlatform;

    @Size(max = 1000)
    @Column(name = "protocols", length = 1000)
    private String protocols;

    @Size(max = 1000)
    @Column(name = "reagentsSupplies", length = 1000)
    private String reagentsSupplies;

    @Size(max = 1000)
    @Column(name = "instrumentsSoftware", length = 1000)
    private String instrumentsSoftware;

    @OneToMany(mappedBy = "request")
    private Set<Form> forms = new LinkedHashSet<>();

    @OneToMany
    private Set<RocheRoyaltyChklist> rocheRoyaltyChklists = new LinkedHashSet<>();

}
