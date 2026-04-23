package edu.mayo.lt.rtubackend.integration.sftp.models.rtu;



import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.Map;

@Setter
@Getter
@Accessors(chain = true)
public class Eform {

	// PreliminaryOrig
	private String proposedEffort;

	private String companyInstitutionYes;

	// FormOrig
	private String formNbr1;

	private String formNbr2;

	private String trackingNumber;

	private String date;

	private String propSubmissionDate;

	private String testName;

	private String productUse;

	private String describeOffLabelDetails;

	private String uRLDetail;

	private String uRL;

	private String docAttached;

	private String intraClinicMail;

	private String sopPublicationYes;

	private String uRLDetail1;

	private String uRL1;

	private String uRLDetail2;

	private String uRL2;

	private String docAttached1;

	private String intraClinicMail1;

	private String analytes;

	private String thirdPartyYes;

	// PersonOrig
	private String lANID;

	private String nameConsultant1;

	private String phoneConsultant1;

	private String email_address;

	private String labConsultant1;

	private String divConsultant1;
	
	private String siteConsultant1;
	
	private String otherSiteConsultant1;

	private String lANID1;

	private String nameConsultant2;

	private String phoneConsultant2;

	private String rcf1email_address;

	private String labConsultant2;

	private String divConsultant2;
	
	private String siteConsultant2;
	
	private String otherSiteConsultant2;

	private String lANID2;

	private String nameSubmitter;

	private String phoneSubmitter;

	private String rcf2email_address;

	private String additionalContactType;
	
	private String additionalContactOtherType;

	private String lANID3;

	private String nameDevTech;

	private String phoneDevTech;

	private String rcf3email_address;

	private String lANID4;

	private String liaisonName;

	private String liaisonLanid;

	// non-saved fields
	private String accepted;

	private String approverSignature;

	// AssayOrig
	private String cGHArray;
	
	private String culture;
	
	private String cISH;

	private String otherAssayTypeDetail;

	private String dNASequencing;

	private String eLISA;

	private String enzymaticAssay;

	private String fISH;

	private String flowCytometry;

	private String genotyping;

	private String hPLC;

	private String immunoassay;
	
	private String mlpa;

	private String immunofluorescence;

	private String massSpectrometry;

	private String multiplexAssay;

	private String other;

	private String pCR;
	
	private String nextGen;

	//PlatformsOrig
	private String luminex;

	private String nucleicAcids;

	private String clickIt;

	private String enzymatic;

	private String bridged;

	private String trackerSys;

	private String prolongGold;

	private String bioprdictive;

	private String none;

	// RequestOrig
	private String diseaseClinicUtilityApps;

	private String interpretations;

	private String describeModificationDetail;

	private String modifyExistTestYes;

	private String externalClientsYes;

	private String pCRbasedYes;

	private String rtuUpdate;

	private String regulatoryClassification;

	private String proficiencyTestingPlan;

	private String propTestDate;

	private String samplePrepMethods;

	private String sentOutsideYes;

	private String platformDetectionMethods;

	private String testCode;

	private String containIPYes;

	private String testPriorityYes;

	private String describePriority;

	// Prelim additions
	private String methodAssay;
	private String diseaseCondition;

	// RTU additions
	private String sharedIdTest;
	private String reportingName, testID, publishedName, secondTestID,
			originalLocation, otherLocation;
	private String testModifications, modifications, testReferenceLab,
			referenceLab, inventionDisclosure;
	private String dlmp, annualVolume, nPPAML, fDAApproved;
	private String instructions, instructionModifications, panelTest,
			panelTestDetails;
	private String currentReportingName, currentTestID, currentPublishedName,
			currentSecondTestID, additionalChanges, existingRtuNbr;
	private String labTest;
	private String kitInsert;
	private String culturesAssay, nextGenAssay, mlpaAssay;
	private String type;
	private String attachments;
	private String reagentsAvailability, reagentsList;
	private String reagentInAlreadyImplementedTest, reagentsDesc;
	private String version;


	// RocheRoyaltyChklist
	public static final String BORRELIA = "BORRELIA";
	public static final String BUFFERAGENT = "BUFFERAGENT";
	public static final String DIRECTAMP = "DIRECTAMP";
	public static final String DNABIND = "DNABIND";
	public static final String DOUBLESTRAND = "DOUBLESTRAND";
	public static final String FLUOROPHORE = "FLUOROPHORE";
	public static final String GLYOPHORINA = "GLYOPHORINA";
	public static final String HLALOCUST = "HLALOCUST";
	public static final String LEGIONELLA = "LEGIONELLA";
	public static final String MENINGITIS = "MENINGITIS";
	public static final String MRNA = "MRNA";
	public static final String NONPROSTATE = "NONPROSTATE";
	public static final String PAC1 = "PAC1";
	public static final String POLYNUCLEOTIDE = "POLYNUCLEOTIDE";
	public static final String PRIMERPAIR = "PRIMERPAIR";
	public static final String RNABUFFER = "RNABUFFER";
	public static final String RPOBGENE = "RPOBGENE";
	public static final String SYBR = "SYBR";
	public static final String TCF1 = "TCF1";
	public static final String TREPONEMA = "TREPONEMA";
	public static final String UNCONVENTNEUCLEO = "UNCONVENTNEUCLEO";
	public static final String INCUBATION = "INCUBATION";

	private Map<String, String> rocheRoyaltyMap = new HashMap<String, String>();

    public static final String LIFE_CYCLE = "LiveCycle";
    public static final String WEB = "Web";
    public static final String LIFE_CYCLE_VERSION = "v1";



    public void setBorreliaYes(String borreliaYes) {
		rocheRoyaltyMap.put(Eform.BORRELIA, borreliaYes);
	}

	public void setBufferAgentYes(String bufferAgentYes) {
		rocheRoyaltyMap.put(Eform.BUFFERAGENT, bufferAgentYes);
	}

	public void setDirectAmpYes(String directAmpYes) {
		rocheRoyaltyMap.put(Eform.DIRECTAMP, directAmpYes);
	}

	public void setDNABindYes(String dNABindYes) {
		rocheRoyaltyMap.put(Eform.DNABIND, dNABindYes);
	}

	public void setDoubleStrandYes(String doubleStrandYes) {
		rocheRoyaltyMap.put(Eform.DOUBLESTRAND, doubleStrandYes);
	}

	public void setFluorophoreYes(String fluorophoreYes) {
		rocheRoyaltyMap.put(Eform.FLUOROPHORE, fluorophoreYes);
	}

	public void setGlyophorinAYes(String glyophorinAYes) {
		rocheRoyaltyMap.put(Eform.GLYOPHORINA, glyophorinAYes);
	}

	public void setHLAlocusYes(String hLAlocusYes) {
		rocheRoyaltyMap.put(Eform.HLALOCUST, hLAlocusYes);
	}

	public void setLegionellaYes(String legionellaYes) {
		rocheRoyaltyMap.put(Eform.LEGIONELLA, legionellaYes);
	}

	public void setMeningitisYes(String meningitisYes) {
		rocheRoyaltyMap.put(Eform.MENINGITIS, meningitisYes);
	}

	public void setMRNAYes(String mRNAYes) {
		rocheRoyaltyMap.put(Eform.MRNA, mRNAYes);
	}

	public void setNonProstateYes(String nonProstateYes) {
		rocheRoyaltyMap.put(Eform.NONPROSTATE, nonProstateYes);
	}

	public void setPAC1Yes(String pAC1Yes) {
		rocheRoyaltyMap.put(Eform.PAC1, pAC1Yes);
	}

	public void setPolynucleotideYes(String polynucleotideYes) {
		rocheRoyaltyMap.put(Eform.POLYNUCLEOTIDE, polynucleotideYes);
	}

	public void setPrimerPairYes(String primerPairYes) {
		rocheRoyaltyMap.put(Eform.PRIMERPAIR, primerPairYes);
	}

	public void setRNABufferYes(String rNABufferYes) {
		rocheRoyaltyMap.put(Eform.RNABUFFER, rNABufferYes);
	}

	public void setRpoBgeneYes(String rpoBgeneYes) {
		rocheRoyaltyMap.put(Eform.RPOBGENE, rpoBgeneYes);
	}

	public void setSYBRYes(String sYBRYes) {
		rocheRoyaltyMap.put(Eform.SYBR, sYBRYes);
	}

	public void setTCF1Yes(String tCF1Yes) {
		rocheRoyaltyMap.put(Eform.TCF1, tCF1Yes);
	}

	public void setTreponemaYes(String treponemaYes) {
		rocheRoyaltyMap.put(Eform.TREPONEMA, treponemaYes);
	}

	public void setUnconventNeucleoYes(String unconventNeucleoYes) {
		rocheRoyaltyMap.put(Eform.UNCONVENTNEUCLEO, unconventNeucleoYes);
	}

	public void setIncubationYes(String incubation) {
		rocheRoyaltyMap.put(Eform.INCUBATION, incubation);
	}



    public static Eform fromMCeForm(MCeform form) {

        Eform eform = new Eform();

        eform.setTrackingNumber(form.getSfMain().getSfInstructions().getTrackingNumber().getTrackingNo());
        eform.setLANID4(form.getSfMain().getSfPatientLiaison().getSfSignature().getLANID());

        // Consultant 1
        eform.setNameConsultant1(form.getSfMain().getSfConsultantOne().getName());
        eform.setLANID(form.getSfMain().getSfConsultantOne().getLANID());
        eform.setPhoneConsultant1(form.getSfMain().getSfConsultantOne().getWorkPhone());
        eform.setEmail_address(form.getSfMain().getSfConsultantOne().getConsultant1Email());
        eform.setLabConsultant1(form.getSfMain().getSfDivLabConsultantOne().getLaboratory());
        eform.setDivConsultant1(form.getSfMain().getSfDivLabConsultantOne().getDivision());
        eform.setSiteConsultant1(form.getSfMain().getSfSiteInfoConsultantOne().getSite());
        eform.setOtherSiteConsultant1(form.getSfMain().getSfSiteInfoConsultantOne().getOtherSite());

        // Consultant 2
        eform.setNameConsultant2(form.getSfMain().getSfConsultantTwo().getName());
        eform.setLANID1(form.getSfMain().getSfConsultantTwo().getLANID());
        eform.setPhoneConsultant2(form.getSfMain().getSfConsultantTwo().getWorkPhone());
        eform.setRcf1email_address(form.getSfMain().getSfConsultantTwo().getConsultant1Email());
        eform.setLabConsultant2(form.getSfMain().getSfDivLabConsultantTwo().getLaboratory());
        eform.setDivConsultant2(form.getSfMain().getSfDivLabConsultantTwo().getDivision());
        eform.setSiteConsultant2(form.getSfMain().getSfSiteInfoConsultantTwo().getSite());
        eform.setOtherSiteConsultant2(form.getSfMain().getSfSiteInfoConsultantTwo().getOtherSite());

        // Additional Contact
        eform.setAdditionalContactType(form.getSfMain().getSfAdditionalContact().getContactJobTitle());
        eform.setAdditionalContactOtherType(form.getSfMain().getSfAdditionalContact().getOtherTitle());
        eform.setNameDevTech(form.getSfMain().getSfAdditionalContact().getContactName());
        eform.setLANID3(form.getSfMain().getSfAdditionalContact().getContactLANID());
        eform.setPhoneDevTech(form.getSfMain().getSfAdditionalContact().getContactPhone());
        eform.setRcf3email_address(form.getSfMain().getSfAdditionalContact().getContactEmail());


        // Submitter
        eform.setNameSubmitter(form.getSfMain().getSfSubmitter().getSubmitterName());
        eform.setLANID2(form.getSfMain().getSfSubmitter().getSubmitterLANID());
        eform.setPhoneSubmitter(form.getSfMain().getSfSubmitter().getSubmitterPhone());
        eform.setRcf2email_address(form.getSfMain().getSfSubmitter().getSubmitterEmail());

        // Liaison
        eform.setLiaisonName(form.getSfMain().getSfPatientLiaison().getSfSignature().getName());
        eform.setLiaisonLanid(form.getSfMain().getSfPatientLiaison().getSfSignature().getLANID());
        eform.setApproverSignature(form.getSfMain().getSfPatientLiaison().getSfSignature().getLANID());
        String accepted = form.getSfMain().getSfPatientLiaison().getSfAccepted().getAcceptedNotAccepted();
        eform.setAccepted(accepted != null && accepted.equalsIgnoreCase("Accepted") ? "true" : "false");

        // Form
        eform.setPropSubmissionDate(form.getSfMain().getSfTestInfo().getProposedDate());
        eform.setTestName(form.getSfMain().getSfTestInfo().getTestName());
        eform.setThirdPartyYes(form.getSfMain().getSfTestInfo().getSfThirdPartyRights().getYesNoThirdPartyRights());

//   todo     eform.setAnalytes(form.getSfMain().getSfTestInfo().getAnalyte());
        eform.setURLDetail("");
        eform.setURL("false");
        eform.setIntraClinicMail("false");
        eform.setURLDetail1("");
        eform.setURL1("false");
        eform.setIntraClinicMail1("false");
        eform.setDate(form.getSfMain().getSfConsultantOne().getTodayDate());
        eform.setSopPublicationYes(form.getSfMain().getSfTestInfo().getSfSOP().getYesNoSOP());
        eform.setAttachments(form.getAttachments());

        // Assay
        eform.setCGHArray(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getCGHArrayCheck()));
        eform.setCISH(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getCISHCheck()));
        eform.setDNASequencing(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getDNACheck()));
        eform.setELISA(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getELISACheck()));
        eform.setEnzymaticAssay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getEnzymaticCheck()));
        eform.setFISH(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getFISHCheck()));
        eform.setFlowCytometry(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getCytometryCheck()));
        eform.setGenotyping(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getGenotypingCheck()));
        eform.setHPLC(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getHPLCCheck()));
        eform.setImmunoassay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getImmunoassayCheck()));
        eform.setImmunofluorescence(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getImmunofluorescenceCheck()));
        eform.setMassSpectrometry(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getMassSpectrometryCheck()));
        eform.setMultiplexAssay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getMultiplexCheck()));
        eform.setOther(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getOtherCheck()));
        eform.setPCR(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getPCRCheck()));
        eform.setOtherAssayTypeDetail(form.getSfMain().getSfTestInfo().getSfAssayType().getOther());
        eform.setCulturesAssay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getCulturesCheck()));
        eform.setMlpaAssay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getMLPACheck()));
        eform.setNextGenAssay(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfAssayType().getNextGenCheck()));

        //Platforms
        eform.setLuminex(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getLuminex()));
//  todo      eform.setNucleicAcids(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getNucleicAcids()));
        eform.setClickIt(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getClickIt()));
        eform.setEnzymatic(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getEnzymatic()));
        eform.setBridged(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getBridged()));
        eform.setTrackerSys(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getTrackerSys()));
        eform.setProlongGold(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getProlongGold()));
//  todo      eform.setBioprdictive(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getBioprdictive()));
        eform.setNone(getBooleanFromInteger(form.getSfMain().getSfTestInfo().getSfPlatforms().getNone()));

        // RTU
        eform.setModifyExistTestYes(form.getSfMain().getSfTestInfo().getSfExistingTestMod().getYesNoList());
//   todo     eform.setPCRbasedYes(form.getSfMain().getSfTestInfo().getSfPCRBasedTest().getYesNoPCRBasedTest());
//   todo     eform.setDiseaseClinicUtilityApps(form.getSfMain().getSfTestInfo().getDiseases());
        eform.setSopPublicationYes(form.getSfMain().getSfTestInfo().getSfSOP().getYesNoSOP());

        // RTU New
        eform.setSharedIdTest(form.getSfMain().getSfTestInfo().getSfSharedIDTest().getYesNoList());
        eform.setReportingName(form.getSfMain().getSfTestInfo().getReportingName());
        eform.setTestID(form.getSfMain().getSfTestInfo().getTestID());
        eform.setPublishedName(form.getSfMain().getSfTestInfo().getPublishedName());
        eform.setSecondTestID(form.getSfMain().getSfTestInfo().getSecondTestID());
        eform.setOriginalLocation(form.getSfMain().getSfTestInfo().getOriginalLocation());
        eform.setOtherLocation(form.getSfMain().getSfTestInfo().getOtherLocation());
        eform.setTestModifications(form.getSfMain().getSfTestInfo().getSfModifiedSharedIDTest().getYesNoList());
        eform.setModifications(form.getSfMain().getSfTestInfo().getSfModifiedSharedIDTest().getModifications());
        eform.setTestReferenceLab(form.getSfMain().getSfTestInfo().getSfReferenceLab().getYesNoReferenceLab());
        eform.setReferenceLab(form.getSfMain().getSfTestInfo().getReferralLab());
        eform.setSentOutsideYes(form.getSfMain().getSfTestInfo().getSfReferenceLab().getYesNoReferenceLab());
//  todo      eform.setDlmp(form.getSfMain().getSfTestInfo().getSfDLMP().getYesNoDLMP());
//  todo      eform.setAnnualVolume(form.getSfMain().getSfTestInfo().getAnnualVolume());
//  todo      eform.setNPPAML(form.getSfMain().getSfTestInfo().getSfNPPAML().getYesNoNPPAAML());
        eform.setFDAApproved(form.getSfMain().getSfTestInfo().getSfFDAApproved().getFDAYesNo());
        eform.setInstructions(form.getSfMain().getSfTestInfo().getSfManufacturerInstructions().getInstructionYesNo());
        eform.setInstructionModifications(form.getSfMain().getSfTestInfo().getModification());
//  todo      eform.setPanelTest(form.getSfMain().getSfTestInfo().getSfPanelTest().getYesNoNAPanelTest());
//  todo      eform.setPanelTestDetails(form.getSfMain().getSfTestInfo().getSfPanelTest().getPanelTestTxt());
        eform.setCurrentReportingName(form.getSfMain().getSfTestInfo().getCurrentReportingName());
        eform.setCurrentTestID(form.getSfMain().getSfTestInfo().getCurrentTestID());
        eform.setCurrentPublishedName(form.getSfMain().getSfTestInfo().getCurrentPublishedName());
        eform.setCurrentSecondTestID(form.getSfMain().getSfTestInfo().getCurrentSecondTestID());
        eform.setExistingRtuNbr(form.getSfMain().getSfTestInfo().getRTUNo());
        eform.setAdditionalChanges(form.getSfMain().getSfTestInfo().getAdditionalChanges());
//  todo      eform.setLabTest(form.getSfMain().getSfTestInfo().getSfLabTest().getYesNoLabTest());
        eform.setKitInsert(form.getSfMain().getSfTestInfo().getSfKitInsert().getYesNoInsert());

//  todo      eform.setReagentsAvailability(form.getSfMain().getSfTestInfo().getSfReagents().getYesNoReagents());
//  todo      eform.setReagentsList(form.getSfMain().getSfTestInfo().getSfReagents().getListReagents());
//  todo      eform.setReagentInAlreadyImplementedTest(form.getSfMain().getSfTestInfo().getSfReagentsSubQA().getYesNoReagents());
//  todo      eform.setReagentsDesc(form.getSfMain().getSfTestInfo().getSfReagentsSubQA().getReagentsKits());
        eform.setType(LIFE_CYCLE);
        eform.setVersion(LIFE_CYCLE_VERSION);

        if (form.getSfMain().getSfTestInfo().getSfInventionDisclosure() != null) {
            eform.setInventionDisclosure(form.getSfMain().getSfTestInfo().getSfInventionDisclosure().getYesNoInventionDisclosure());
        }

        // Roche Royalty
//  todo      eform.setTCF1Yes(form.getSfMain().getSfTestInfo().getSfRocheRoyaltyChecklist().getYesNoDetected());
//  todo      eform.setMRNAYes(form.getSfMain().getSfTestInfo().getSfRocheRoyaltyChecklist().getYesNoMeasured());


        return eform;
    }

    private static String getBooleanFromInteger(short value) {
        return value > 0 ? "true" : "false";
    }

}
