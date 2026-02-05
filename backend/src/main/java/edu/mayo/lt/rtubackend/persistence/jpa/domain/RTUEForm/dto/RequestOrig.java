package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;



@Getter
@Setter
@Accessors(chain = true)
public class RequestOrig {

	private Long id;
	private Long pcrOrigId;
	private Long assayOrigId;
	private Long platformsOrigId;
	private String updt_user;
	private Date updt_time;
	private Long formOrigId;
	private String testCode;
	private boolean modstoExistingTest;
	private Date propGoliveDt;
	private boolean sentOutsideMayo;
	private boolean offeredToExClients;
	private String techPlatform;
	private String profTestingPlan;
	private String diseaseClinApps;
	private String samplePrep;
	private boolean luminexPlatform;
	private boolean pcrBasedTest;
	private boolean mlpaBasedTest;
	private boolean rtuUpdate;
	private boolean regulatoryClassification;
	private String interpretations;
	private boolean screeningTest;
	private boolean reflexTest;
	private boolean notApplicable;
	private boolean partOfPanel;
	private boolean validationIP;
	private boolean prelimFormSubmitted;
	private String modDesc;
	private boolean prioritized;
	private String prioritizationDesc;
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


}
