package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;


@Getter
@Setter
@Accessors(chain = true)
public class Request {

	private Long id;
	private Date updt_time;
	private String updt_user;
	private Long pcrId;
	private Long assayId;
	private Long platformsId;
	private Long specialRequestId;
	private String testCode;
	private boolean modstoExistingTest;
	private String modDesc;
	private Date propGoliveDt;
	private Date regulatoryDueDt;
	private boolean sentOutsideMayo;
	private boolean offeredToExClients;
	private String techPlatform;
	private String diseaseClinApps;
	private String samplePrep;
	private boolean luminexPlatform;
	private boolean pcrBasedTest;
	private boolean mlpaBasedTest;
	private boolean rtuUpdate;
	private boolean regulatoryClassification;
	// private boolean luminexBasedTest;
	private String interpretations;
	private boolean screeningTest;
	private boolean reflexTest;
	private boolean partOfPanel;
	private boolean notApplicable;
	private boolean validationIP;
	private boolean prelimFormSubmitted;
	private boolean specialRTURequest;
	private Long regulatoryId;
	private boolean prioritization;
	private String prioritizationDesc;
	private boolean applyRocheRoyalty;
	private String rocheRoyaltyNotes;
	// new fields for new lifecycle
	private boolean listITReq;
	private boolean sharedIDTest;
	private String reportingName;
	private String testID;
	private String publishedName;
	private String secondTestID;
	private String originalLocation;
	private String otherLocation;
	private boolean testModifications;
	private String modifications;
	private boolean referenceLab;
	private boolean inventionDisclosure;
	private String referenceLabDes;

	private boolean dlmp;
	private String annualVolume;
	private boolean nppaaml;
	private String fdaApproved;
	private String fdaApprovedKitInsert;
	private boolean fdaInstruction;
	private String instructionModification;
	private boolean panelTest;
	private String panelTestDetails;
	private String currentReportingName;
	private String currentTestID;
	private String currentPublishedName;
	private String currentSecondTestID;
	private String additionalChanges;
	private boolean labDevTest;
	private String preTrackingNumber;

	private String reagentsAvailability;
	private String reagentsList;
	private String reagentInAlreadyImplementedTest;
	private String reagentsDesc;
	private String existingRtuNbr;

	private String termAndAbbrev;
	private String specimenType;
	private String systemPlatform;
	private String protocols;
	private String reagentsSupplies;
	private String instrumentsSoftware;

}
