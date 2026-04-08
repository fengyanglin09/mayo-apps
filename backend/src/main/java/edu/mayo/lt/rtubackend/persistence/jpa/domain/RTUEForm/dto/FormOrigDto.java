package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.Set;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.convertToBoolean;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.parseDateToInstant;

/**
 * DTO for {@link FormOrig}
 */
@Value
public class FormOrigDto implements Serializable {
    Long id;
//    RequestOrigDto requestOrig;
//    PreliminaryOrigDto preliminaryOrig;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    @Size(max = 30)
    String trackingNumber;
    Instant submittedDt;
    Instant propSubDt;
    String testName;
    @Size(max = 100)
    String productUse;
    String productUseDesc;
    String kitURL;
    @NotNull
    Boolean kitLinked;
    @NotNull
    Boolean kitAttached;
    @NotNull
    Boolean kitMailed;
    @NotNull
    Boolean haveSOP;
    String sopURL;
    @NotNull
    Boolean sopLinked;
    @NotNull
    Boolean sopAttached;
    @NotNull
    Boolean sopMailed;
    String analytes;
    @NotNull
    Boolean thirdPartyRights;
    @Size(max = 500)
    String methodAssay;
    @Size(max = 250)
    String diseaseCondition;
    @NotNull
    Boolean haveKit;
    @Size(max = 30)
    String type;
    String attachments;
    @Size(max = 10)
    String version;

    public static FormOrigDto fromEntity(FormOrig entity) {
        if (entity == null) {
            return null;
        }

        return new FormOrigDto(
                entity.getId(),
                entity.getUpdtUser(),
                entity.getUpdtTime(),
                entity.getTrackingNumber(),
                entity.getSubmittedDt(),
                entity.getPropSubDt(),
                entity.getTestName(),
                entity.getProductUse(),
                entity.getProductUseDesc(),
                entity.getKitURL(),
                entity.getKitLinked(),
                entity.getKitAttached(),
                entity.getKitMailed(),
                entity.getHaveSOP(),
                entity.getSopURL(),
                entity.getSopLinked(),
                entity.getSopAttached(),
                entity.getSopMailed(),
                entity.getAnalytes(),
                entity.getThirdPartyRights(),
                entity.getMethodAssay(),
                entity.getDiseaseCondition(),
                entity.getHaveKit(),
                entity.getType(),
                entity.getAttachments(),
                entity.getVersion()
        );
    }


    public static FormOrig eFormToFormOrig (Eform eform) {
        FormOrig formOrig = new FormOrig();

        formOrig.setUpdtUser(eform.getLANID4());
        formOrig.setUpdtTime(Instant.now());
        formOrig.setTrackingNumber(eform.getTrackingNumber());

        formOrig.setSubmittedDt(parseDateToInstant(eform.getDate()));
        formOrig.setPropSubDt(parseDateToInstant(eform.getPropSubmissionDate()));

        formOrig.setTestName(eform.getTestName());
        formOrig.setProductUse(eform.getProductUse());
        formOrig.setProductUseDesc(eform.getDescribeOffLabelDetails());
        formOrig.setKitURL(eform.getURLDetail());
        formOrig.setKitLinked(convertToBoolean(eform.getURL()));
        formOrig.setKitAttached(convertToBoolean(eform.getDocAttached()));
        formOrig.setKitMailed(convertToBoolean(eform.getIntraClinicMail()));
        formOrig.setHaveSOP(convertToBoolean(eform.getSopPublicationYes()));
        formOrig.setSopURL(eform.getURLDetail1());
        formOrig.setSopLinked(convertToBoolean(eform.getURL1()));
        formOrig.setSopAttached(convertToBoolean(eform.getDocAttached1()));
        formOrig.setSopMailed(convertToBoolean(eform.getIntraClinicMail1()));
        formOrig.setAnalytes(eform.getAnalytes());
        formOrig.setMethodAssay(eform.getMethodAssay());
        formOrig.setDiseaseCondition(eform.getDiseaseCondition());
        formOrig.setThirdPartyRights(convertToBoolean(eform.getThirdPartyYes()));
        formOrig.setHaveKit(convertToBoolean(eform.getKitInsert()));
        formOrig.setType(eform.getType());
        formOrig.setVersion(eform.getVersion());
        formOrig.setAttachments(eform.getAttachments());

        return formOrig;
    }


}
