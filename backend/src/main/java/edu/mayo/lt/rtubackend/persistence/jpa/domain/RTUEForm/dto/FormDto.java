package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormOrig;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.AppPropertyRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.ProductUseDefRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Form}
 */
@Value
public class FormDto implements Serializable {
    Long id;
    StatusDto status;
    RequestDto request;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 30)
    String trackingNumber;
    Instant submittedDt;
    Instant propSubDt;
    String testName;
    String productUseDesc;
    @NotNull
    Boolean kitLinked;
    @NotNull
    Boolean kitAttached;
    @NotNull
    Boolean kitMailed;
    @NotNull
    Boolean haveSop;
    @NotNull
    Boolean sopLinked;
    @NotNull
    Boolean sopAttached;
    @NotNull
    Boolean sopMailed;
    String analytes;
    @NotNull
    Boolean thirdPartyRights;
    Boolean regulatoryAssigned;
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


    public static Form formOrigToForm(FormOrig formOrig, ProductUseDefRepository productUseDefRepository, AppPropertyRepository appPropertyRepository) {
        Form form = new Form();

        form.setUpdtUser(formOrig.getUpdtUser());
        form.setTrackingNumber(formOrig.getTrackingNumber());
        form.setSubmittedDt(formOrig.getSubmittedDt());
        form.setPropSubDt(formOrig.getPropSubDt());
        form.setTestName(formOrig.getTestName());

        productUseDefRepository.findByProductUseIgnoreCase(formOrig.getProductUse())
                        .ifPresentOrElse(form::setProductUseDef,
                                () ->  form.setProductUseDef(null)
                        );

        form.setProductUseDesc(formOrig.getProductUseDesc());
        form.setKitLinked(formOrig.getKitLinked());
        form.setKitAttached(formOrig.getKitAttached());
        form.setKitMailed(formOrig.getKitMailed());
        form.setHaveSop(formOrig.getHaveSOP());
        form.setSopLinked(formOrig.getSopLinked());
        form.setSopAttached(formOrig.getSopAttached());
        form.setSopMailed(formOrig.getSopMailed());
        form.setAnalytes(formOrig.getAnalytes());
        form.setMethodAssay(formOrig.getMethodAssay());
        form.setDiseaseCondition(formOrig.getDiseaseCondition());
        form.setThirdPartyRights(formOrig.getThirdPartyRights());
        appPropertyRepository.findByNameIgnoreCase("RegulatoryAssigned")
                .ifPresentOrElse(
                        property -> form.setRegulatoryAssigned(Boolean.valueOf(property.getValue().toLowerCase())),
                        () -> form.setRegulatoryAssigned(false)
                );
        form.setHaveKit(formOrig.getHaveKit());
        form.setType(formOrig.getType());
        form.setVersion(formOrig.getVersion());
        form.setAttachments(formOrig.getAttachments());

        return form;
    }

    public static FormDto fromEntity(Form entity) {
        if (entity == null) return null;
        return new FormDto(
            entity.getId(),
            entity.getStatus() != null ? new StatusDto(
                entity.getStatus().getId(),
                null, // PriorityDto, can be filled if needed
                entity.getStatus().getUserId(),
                entity.getStatus().getUpdtUser(),
                entity.getStatus().getUpdtTime(),
                entity.getStatus().getFinalDispDt(),
                entity.getStatus().getLicensingCompletionDt(),
                entity.getStatus().getNotes(),
                entity.getStatus().getVfyTestImplDt()
            ) : null,
            entity.getRequest() != null ? RequestDto.fromEntity(entity.getRequest()) : null,
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getTrackingNumber(),
            entity.getSubmittedDt(),
            entity.getPropSubDt(),
            entity.getTestName(),
            entity.getProductUseDesc(),
            entity.getKitLinked(),
            entity.getKitAttached(),
            entity.getKitMailed(),
            entity.getHaveSop(),
            entity.getSopLinked(),
            entity.getSopAttached(),
            entity.getSopMailed(),
            entity.getAnalytes(),
            entity.getThirdPartyRights(),
            entity.getRegulatoryAssigned(),
            entity.getMethodAssay(),
            entity.getDiseaseCondition(),
            entity.getHaveKit(),
            entity.getType(),
            entity.getAttachments(),
            entity.getVersion()
        );
    }

    public static Form toEntity(FormDto dto) {
        if (dto == null) return null;
        Form entity = new Form();
        entity.setId(dto.getId());
        // Status and Request should be set by their own mappers or services if needed
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setTrackingNumber(dto.getTrackingNumber());
        entity.setSubmittedDt(dto.getSubmittedDt());
        entity.setPropSubDt(dto.getPropSubDt());
        entity.setTestName(dto.getTestName());
        entity.setProductUseDesc(dto.getProductUseDesc());
        entity.setKitLinked(dto.getKitLinked());
        entity.setKitAttached(dto.getKitAttached());
        entity.setKitMailed(dto.getKitMailed());
        entity.setHaveSop(dto.getHaveSop());
        entity.setSopLinked(dto.getSopLinked());
        entity.setSopAttached(dto.getSopAttached());
        entity.setSopMailed(dto.getSopMailed());
        entity.setAnalytes(dto.getAnalytes());
        entity.setThirdPartyRights(dto.getThirdPartyRights());
        entity.setRegulatoryAssigned(dto.getRegulatoryAssigned());
        entity.setMethodAssay(dto.getMethodAssay());
        entity.setDiseaseCondition(dto.getDiseaseCondition());
        entity.setHaveKit(dto.getHaveKit());
        entity.setType(dto.getType());
        entity.setAttachments(dto.getAttachments());
        entity.setVersion(dto.getVersion());
        return entity;
    }
}
