package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RequestOrig;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.enums.YnuEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.time.Instant;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.convertToBoolean;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.parseDateToInstant;

/**
 * DTO for {@link RequestOrig}
 */
@Value
public class RequestOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    String interpretations;
    @NotNull
    Boolean pcrBasedTest;
    @NotNull
    Boolean luminexPlatform;
    String samplePrep;
    String diseaseClinApps;
    @Size(max = 255)
    String profTestingPlan;
    String techPlatform;
    @NotNull
    Boolean offeredToExClients;
    @NotNull
    Boolean sentOutsideMayo;
    Instant propGoliveDt;
    @NotNull
    Boolean modstoExistingTest;
    String modDesc;
    @Size(max = 10)
    String testCode;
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
    Boolean mlpaBasedTest;
    @NotNull
    Boolean rtuUpdate;
    @NotNull
    Boolean regulatoryClassification;
    @NotNull
    Boolean prioritized;
    String prioritizationDesc;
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


    public static RequestOrig eformToRequestOrig(Eform eform){
        RequestOrig requestOrig = new RequestOrig();

        requestOrig.setUpdtUser(eform.getLANID4());
        requestOrig.setPropGoliveDt(parseDateToInstant(eform.getPropTestDate()));

        requestOrig.setDiseaseClinApps(eform.getDiseaseClinicUtilityApps());
        requestOrig.setInterpretations(eform.getInterpretations());
        requestOrig.setModDesc(eform.getDescribeModificationDetail());
        requestOrig.setProfTestingPlan(eform.getProficiencyTestingPlan());
        requestOrig.setSamplePrep(eform.getSamplePrepMethods());
        requestOrig.setTechPlatform(eform.getPlatformDetectionMethods());
        requestOrig.setTestCode(eform.getTestCode());
        requestOrig.setTestModifications(convertToBoolean(eform.getTestModifications()));
        requestOrig.setModifications(eform.getModifications());
        requestOrig.setModstoExistingTest(convertToBoolean(eform.getModifyExistTestYes()));
        requestOrig.setOfferedToExClients(convertToBoolean(eform.getExternalClientsYes()));
        requestOrig.setPcrBasedTest(convertToBoolean(eform.getPCRbasedYes()));
        requestOrig.setRtuUpdate(convertToBoolean(eform.getRtuUpdate()));
        requestOrig.setRegulatoryClassification(convertToBoolean(eform.getRegulatoryClassification()));
        requestOrig.setSentOutsideMayo(convertToBoolean(eform.getSentOutsideYes()));
        requestOrig.setValidationIP(convertToBoolean(eform.getContainIPYes()));
        requestOrig.setPrioritized(convertToBoolean(eform.getTestPriorityYes()));
        requestOrig.setPrioritizationDesc(eform.getDescribePriority());
        requestOrig.setSharedIDTest(convertToBoolean(eform.getSharedIdTest()));
        requestOrig.setReportingName(eform.getReportingName());
        requestOrig.setTestID(eform.getTestID());
        requestOrig.setPublishedName(eform.getPublishedName());
        requestOrig.setSecondTestID(eform.getSecondTestID());
        requestOrig.setOriginalLocation(eform.getOriginalLocation());
        requestOrig.setOtherLocation(eform.getOtherLocation());
        requestOrig.setReferenceLab(convertToBoolean(eform.getTestReferenceLab()));
        requestOrig.setInventionDisclosure(convertToBoolean(eform.getInventionDisclosure()));
        requestOrig.setReferenceLabDes(eform.getReferenceLab());
        requestOrig.setDlmp(convertToBoolean(eform.getDlmp()));
        requestOrig.setAnnualVolume(eform.getAnnualVolume());
        requestOrig.setNppaaml(convertToBoolean(eform.getNPPAML()));
        requestOrig.setFdaApproved(StringUtils.isEmpty(eform.getFDAApproved()) ? null : YnuEnum.valueOf(eform.getFDAApproved()).getEnumVal());
        requestOrig.setFdaInstruction(convertToBoolean(eform.getInstructions()));
        requestOrig.setInstructionModification(eform.getInstructionModifications());
        requestOrig.setPanelTest(convertToBoolean(eform.getPanelTest()));
        requestOrig.setPanelTestDetails(eform.getPanelTestDetails());
        requestOrig.setCurrentReportingName(eform.getCurrentReportingName());
        requestOrig.setCurrentTestID(eform.getCurrentTestID());
        requestOrig.setCurrentPublishedName(eform.getCurrentPublishedName());
        requestOrig.setCurrentSecondTestID(eform.getCurrentSecondTestID());
        requestOrig.setAdditionalChanges(eform.getAdditionalChanges());
        requestOrig.setLabDevTest(convertToBoolean(eform.getLabTest()));

        requestOrig.setReagentsAvailability(StringUtils.isEmpty(eform.getReagentsAvailability()) ? null : YnuEnum.valueOf(eform.getReagentsAvailability()).getEnumVal());
        requestOrig.setReagentsList(eform.getReagentsList());
        requestOrig.setReagentInAlreadyImplementedTest(StringUtils.isEmpty(eform.getReagentInAlreadyImplementedTest())? null :YnuEnum.valueOf(eform.getReagentInAlreadyImplementedTest()).getEnumVal());
        requestOrig.setReagentsDesc(eform.getReagentsDesc());
        requestOrig.setExistingRtuNbr(eform.getExistingRtuNbr());


        return requestOrig;
    }

}
