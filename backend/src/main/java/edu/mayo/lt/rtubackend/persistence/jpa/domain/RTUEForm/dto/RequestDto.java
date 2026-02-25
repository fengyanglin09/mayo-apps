package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Request;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RequestOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Request}
 */
@Value
public class RequestDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 10)
    String testCode;
    @NotNull
    Boolean modstoExistingTest;
    String modDesc;
    Instant propGoliveDt;
    @NotNull
    Boolean sentOutsideMayo;
    @NotNull
    Boolean offeredToExClients;
    String techPlatform;
    @Size(max = 255)
    String profTestingPlan;
    String diseaseClinApps;
    String samplePrep;
    @NotNull
    Boolean luminexPlatform;
    @NotNull
    Boolean pcrBasedTest;
    String interpretations;
    @NotNull
    Boolean screeningTest;
    @NotNull
    Boolean reflexTest;
    @NotNull
    Boolean partOfPanel;
    @NotNull
    Boolean notApplicable;
    @NotNull
    Boolean validationIP;
    @NotNull
    Boolean prelimFormSubmitted;
    @NotNull
    Boolean specialRTURequest;
    @NotNull
    Boolean mlpaBasedTest;
    Instant regulatoryDueDt;
    @NotNull
    Boolean rtuUpdate;
    @NotNull
    Boolean regulatoryClassification;
    @NotNull
    Boolean prioritization;
    String prioritizationDesc;
    @NotNull
    Boolean applyRocheRoyalty;
    String rocheRoyaltyNotes;
    Character prcBasedTest2;
    @NotNull
    Boolean listITReq;
    @NotNull
    Boolean sharedIDTest;
    @Size(max = 50)
    String reportingName;
    @Size(max = 50)
    String testID;
    @Size(max = 50)
    String publishedName;
    @Size(max = 50)
    String secondTestID;
    @Size(max = 50)
    String originalLocation;
    @Size(max = 50)
    String otherLocation;
    @NotNull
    Boolean testModifications;
    @Size(max = 1000)
    String modifications;
    @NotNull
    Boolean referenceLab;
    @Size(max = 500)
    String referenceLabDes;
    @NotNull
    Boolean dlmp;
    @Size(max = 1000)
    String annualVolume;
    @NotNull
    Boolean nppaaml;
    @NotNull
    Character fdaApproved;
    @NotNull
    Boolean fdaInstruction;
    @Size(max = 1000)
    String instructionModification;
    @NotNull
    Boolean panelTest;
    @Size(max = 1000)
    String panelTestDetails;
    @Size(max = 50)
    String currentReportingName;
    @Size(max = 50)
    String currentTestID;
    @Size(max = 50)
    String currentPublishedName;
    @Size(max = 50)
    String currentSecondTestID;
    @Size(max = 1000)
    String additionalChanges;
    @NotNull
    Boolean labDevTest;
    @Size(max = 100)
    String preTrackingNumber;
    @NotNull
    Boolean inventionDisclosure;
    Character reagentsAvailability;
    Character reagentInAlreadyImplementedTest;
    String reagentsList;
    String reagentsDesc;
    String existingRtuNbr;
    @Size(max = 1000)
    String fdaApprovedKitInsert;
    @Size(max = 1000)
    String termAndAbbrev;
    @Size(max = 1000)
    String specimenType;
    @Size(max = 1000)
    String systemPlatform;
    @Size(max = 1000)
    String protocols;
    @Size(max = 1000)
    String reagentsSupplies;
    @Size(max = 1000)
    String instrumentsSoftware;
    
    
    public static Request requestOrigToRequest(RequestOrig requestOrig) {
        Request request = new Request();

        request.setUpdtUser(requestOrig.getUpdtUser());
        request.setTestCode(requestOrig.getTestCode());
        request.setModstoExistingTest(requestOrig.getModstoExistingTest());
        request.setModDesc(requestOrig.getModDesc());
        request.setPropGoliveDt(requestOrig.getPropGoliveDt());
        request.setSentOutsideMayo(requestOrig.getSentOutsideMayo());
        request.setOfferedToExClients(requestOrig.getOfferedToExClients());
        request.setTechPlatform(requestOrig.getTechPlatform());
        request.setDiseaseClinApps(requestOrig.getDiseaseClinApps());
        request.setSamplePrep(requestOrig.getSamplePrep());
        request.setLuminexPlatform(requestOrig.getLuminexPlatform());
        request.setPcrBasedTest(requestOrig.getPcrBasedTest());
        request.setMlpaBasedTest(requestOrig.getMlpaBasedTest());
        request.setRtuUpdate(requestOrig.getRtuUpdate());
        request.setRegulatoryClassification(requestOrig.getRegulatoryClassification());
        request.setInterpretations(requestOrig.getInterpretations());
        request.setScreeningTest(requestOrig.getScreeningTest());
        request.setReflexTest(requestOrig.getReflexTest());
        request.setPartOfPanel(requestOrig.getPartOfPanel());
        request.setValidationIP(requestOrig.getValidationIP());
        request.setPrelimFormSubmitted(requestOrig.getPrelimFormSubmitted());
        request.setPrioritization(requestOrig.getPrioritized());
        request.setPrioritizationDesc(requestOrig.getPrioritizationDesc());
        request.setListITReq(requestOrig.getListITReq());
        request.setSharedIDTest(requestOrig.getSharedIDTest());
        request.setReportingName(requestOrig.getReportingName());
        request.setTestID(requestOrig.getTestID());
        request.setPublishedName(requestOrig.getPublishedName());
        request.setSecondTestID(requestOrig.getSecondTestID());
        request.setOriginalLocation(requestOrig.getOriginalLocation());
        request.setOtherLocation(requestOrig.getOtherLocation());
        request.setTestModifications(requestOrig.getTestModifications());
        request.setModifications(requestOrig.getModifications());
        request.setReferenceLab(requestOrig.getReferenceLab());
        request.setInventionDisclosure(requestOrig.getInventionDisclosure());
        request.setReferenceLabDes(requestOrig.getReferenceLabDes());
        request.setDlmp(requestOrig.getDlmp());
        request.setAnnualVolume(requestOrig.getAnnualVolume());
        request.setNppaaml(requestOrig.getNppaaml());
        request.setFdaApproved(requestOrig.getFdaApproved());
        request.setFdaInstruction(requestOrig.getFdaInstruction());
        request.setInstructionModification(requestOrig.getInstructionModification());
        request.setPanelTest(requestOrig.getPanelTest());
        request.setPanelTestDetails(requestOrig.getPanelTestDetails());
        request.setCurrentReportingName(requestOrig.getCurrentReportingName());
        request.setCurrentTestID(requestOrig.getCurrentTestID());
        request.setCurrentPublishedName(requestOrig.getCurrentPublishedName());
        request.setCurrentSecondTestID(requestOrig.getCurrentSecondTestID());
        request.setAdditionalChanges(requestOrig.getAdditionalChanges());
        request.setLabDevTest(requestOrig.getLabDevTest());
        request.setPreTrackingNumber(requestOrig.getPreTrackingNumber());
        request.setReagentsAvailability(requestOrig.getReagentsAvailability());
        request.setReagentsList(requestOrig.getReagentsList());
        request.setReagentInAlreadyImplementedTest(requestOrig.getReagentInAlreadyImplementedTest());
        request.setReagentsDesc(requestOrig.getReagentsDesc());
        request.setExistingRtuNbr(requestOrig.getExistingRtuNbr());
        
        return request;
    }

    public static RequestDto fromEntity(Request entity) {
        if (entity == null) return null;
        return new RequestDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getTestCode(),
            entity.getModstoExistingTest(),
            entity.getModDesc(),
            entity.getPropGoliveDt(),
            entity.getSentOutsideMayo(),
            entity.getOfferedToExClients(),
            entity.getTechPlatform(),
            entity.getProfTestingPlan(),
            entity.getDiseaseClinApps(),
            entity.getSamplePrep(),
            entity.getLuminexPlatform(),
            entity.getPcrBasedTest(),
            entity.getInterpretations(),
            entity.getScreeningTest(),
            entity.getReflexTest(),
            entity.getPartOfPanel(),
            entity.getNotApplicable(),
            entity.getValidationIP(),
            entity.getPrelimFormSubmitted(),
            entity.getSpecialRTURequest(),
            entity.getMlpaBasedTest(),
            entity.getRegulatoryDueDt(),
            entity.getRtuUpdate(),
            entity.getRegulatoryClassification(),
            entity.getPrioritization(),
            entity.getPrioritizationDesc(),
            entity.getApplyRocheRoyalty(),
            entity.getRocheRoyaltyNotes(),
            entity.getPrcBasedTest2(),
            entity.getListITReq(),
            entity.getSharedIDTest(),
            entity.getReportingName(),
            entity.getTestID(),
            entity.getPublishedName(),
            entity.getSecondTestID(),
            entity.getOriginalLocation(),
            entity.getOtherLocation(),
            entity.getTestModifications(),
            entity.getModifications(),
            entity.getReferenceLab(),
            entity.getReferenceLabDes(),
            entity.getDlmp(),
            entity.getAnnualVolume(),
            entity.getNppaaml(),
            entity.getFdaApproved(),
            entity.getFdaInstruction(),
            entity.getInstructionModification(),
            entity.getPanelTest(),
            entity.getPanelTestDetails(),
            entity.getCurrentReportingName(),
            entity.getCurrentTestID(),
            entity.getCurrentPublishedName(),
            entity.getCurrentSecondTestID(),
            entity.getAdditionalChanges(),
            entity.getLabDevTest(),
            entity.getPreTrackingNumber(),
            entity.getInventionDisclosure(),
            entity.getReagentsAvailability(),
            entity.getReagentInAlreadyImplementedTest(),
            entity.getReagentsList(),
            entity.getReagentsDesc(),
            entity.getExistingRtuNbr(),
            entity.getFdaApprovedKitInsert(),
            entity.getTermAndAbbrev(),
            entity.getSpecimenType(),
            entity.getSystemPlatform(),
            entity.getProtocols(),
            entity.getReagentsSupplies(),
            entity.getInstrumentsSoftware()
        );
    }

    public static Request toEntity(RequestDto dto) {
        if (dto == null) return null;
        Request entity = new Request();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setTestCode(dto.getTestCode());
        entity.setModstoExistingTest(dto.getModstoExistingTest());
        entity.setModDesc(dto.getModDesc());
        entity.setPropGoliveDt(dto.getPropGoliveDt());
        entity.setSentOutsideMayo(dto.getSentOutsideMayo());
        entity.setOfferedToExClients(dto.getOfferedToExClients());
        entity.setTechPlatform(dto.getTechPlatform());
        entity.setProfTestingPlan(dto.getProfTestingPlan());
        entity.setDiseaseClinApps(dto.getDiseaseClinApps());
        entity.setSamplePrep(dto.getSamplePrep());
        entity.setLuminexPlatform(dto.getLuminexPlatform());
        entity.setPcrBasedTest(dto.getPcrBasedTest());
        entity.setInterpretations(dto.getInterpretations());
        entity.setScreeningTest(dto.getScreeningTest());
        entity.setReflexTest(dto.getReflexTest());
        entity.setPartOfPanel(dto.getPartOfPanel());
        entity.setNotApplicable(dto.getNotApplicable());
        entity.setValidationIP(dto.getValidationIP());
        entity.setPrelimFormSubmitted(dto.getPrelimFormSubmitted());
        entity.setSpecialRTURequest(dto.getSpecialRTURequest());
        entity.setMlpaBasedTest(dto.getMlpaBasedTest());
        entity.setRegulatoryDueDt(dto.getRegulatoryDueDt());
        entity.setRtuUpdate(dto.getRtuUpdate());
        entity.setRegulatoryClassification(dto.getRegulatoryClassification());
        entity.setPrioritization(dto.getPrioritization());
        entity.setPrioritizationDesc(dto.getPrioritizationDesc());
        entity.setApplyRocheRoyalty(dto.getApplyRocheRoyalty());
        entity.setRocheRoyaltyNotes(dto.getRocheRoyaltyNotes());
        entity.setPrcBasedTest2(dto.getPrcBasedTest2());
        entity.setListITReq(dto.getListITReq());
        entity.setSharedIDTest(dto.getSharedIDTest());
        entity.setReportingName(dto.getReportingName());
        entity.setTestID(dto.getTestID());
        entity.setPublishedName(dto.getPublishedName());
        entity.setSecondTestID(dto.getSecondTestID());
        entity.setOriginalLocation(dto.getOriginalLocation());
        entity.setOtherLocation(dto.getOtherLocation());
        entity.setTestModifications(dto.getTestModifications());
        entity.setModifications(dto.getModifications());
        entity.setReferenceLab(dto.getReferenceLab());
        entity.setReferenceLabDes(dto.getReferenceLabDes());
        entity.setDlmp(dto.getDlmp());
        entity.setAnnualVolume(dto.getAnnualVolume());
        entity.setNppaaml(dto.getNppaaml());
        entity.setFdaApproved(dto.getFdaApproved());
        entity.setFdaInstruction(dto.getFdaInstruction());
        entity.setInstructionModification(dto.getInstructionModification());
        entity.setPanelTest(dto.getPanelTest());
        entity.setPanelTestDetails(dto.getPanelTestDetails());
        entity.setCurrentReportingName(dto.getCurrentReportingName());
        entity.setCurrentTestID(dto.getCurrentTestID());
        entity.setCurrentPublishedName(dto.getCurrentPublishedName());
        entity.setCurrentSecondTestID(dto.getCurrentSecondTestID());
        entity.setAdditionalChanges(dto.getAdditionalChanges());
        entity.setLabDevTest(dto.getLabDevTest());
        entity.setPreTrackingNumber(dto.getPreTrackingNumber());
        entity.setInventionDisclosure(dto.getInventionDisclosure());
        entity.setReagentsAvailability(dto.getReagentsAvailability());
        entity.setReagentInAlreadyImplementedTest(dto.getReagentInAlreadyImplementedTest());
        entity.setReagentsList(dto.getReagentsList());
        entity.setReagentsDesc(dto.getReagentsDesc());
        entity.setExistingRtuNbr(dto.getExistingRtuNbr());
        entity.setFdaApprovedKitInsert(dto.getFdaApprovedKitInsert());
        entity.setTermAndAbbrev(dto.getTermAndAbbrev());
        entity.setSpecimenType(dto.getSpecimenType());
        entity.setSystemPlatform(dto.getSystemPlatform());
        entity.setProtocols(dto.getProtocols());
        entity.setReagentsSupplies(dto.getReagentsSupplies());
        entity.setInstrumentsSoftware(dto.getInstrumentsSoftware());
        return entity;
    }
}
