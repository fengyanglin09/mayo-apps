package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.AssayOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.Set;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.convertToBoolean;

/**
 * DTO for {@link AssayOrig}
 */
@Value
public class AssayOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    Boolean cghArray;
    @NotNull
    Boolean cish;
    @NotNull
    Boolean dnaSeq;
    @NotNull
    Boolean elisa;
    @NotNull
    Boolean enzymaticAssay;
    @NotNull
    Boolean fish;
    @NotNull
    Boolean flowCytometry;
    @NotNull
    Boolean genotyping;
    @NotNull
    Boolean hplc;
    @NotNull
    Boolean immunoassay;
    @NotNull
    Boolean immunoFl;
    @NotNull
    Boolean massSpec;
    @NotNull
    Boolean multiplexSpec;
    @NotNull
    Boolean pcr;
    @NotNull
    Boolean other;
    @Size(max = 255)
    String description;
    @NotNull
    Boolean culture;
    @NotNull
    Boolean mlpa;
    @NotNull
    Boolean nextGen;

    public static AssayOrigDto fromEntity(AssayOrig entity) {
        if (entity == null) {
            return null;
        }

        return new AssayOrigDto(
                entity.getId(),
                entity.getUpdtUser(),
                entity.getUpdtTime(),
                entity.getCghArray(),
                entity.getCish(),
                entity.getDnaSeq(),
                entity.getElisa(),
                entity.getEnzymaticAssay(),
                entity.getFish(),
                entity.getFlowCytometry(),
                entity.getGenotyping(),
                entity.getHplc(),
                entity.getImmunoassay(),
                entity.getImmunoFl(),
                entity.getMassSpec(),
                entity.getMultiplexSpec(),
                entity.getPcr(),
                entity.getOther(),
                entity.getDescription(),
                entity.getCulture(),
                entity.getMlpa(),
                entity.getNextGen()
        );
    }


    public static AssayOrig eFormToAssayOrig(Eform eform) {
        AssayOrig assayOrig = new AssayOrig();
        String user = eform.getLANID4();
        assayOrig.setUpdtUser(user);
        assayOrig.setUpdtTime(Instant.now());
        assayOrig.setCghArray(convertToBoolean(eform.getCGHArray()));
        assayOrig.setCish(convertToBoolean(eform.getCISH()));
        assayOrig.setDnaSeq(convertToBoolean(eform.getDNASequencing()));
        assayOrig.setElisa(convertToBoolean(eform.getELISA()));
        assayOrig.setEnzymaticAssay(convertToBoolean(eform.getEnzymaticAssay()));
        assayOrig.setFish(convertToBoolean(eform.getFISH()));
        assayOrig.setFlowCytometry(convertToBoolean(eform.getFlowCytometry()));
        assayOrig.setGenotyping(convertToBoolean(eform.getGenotyping()));
        assayOrig.setHplc(convertToBoolean(eform.getHPLC()));
        assayOrig.setImmunoassay(convertToBoolean(eform.getImmunoassay()));
        assayOrig.setImmunoFl(convertToBoolean(eform.getImmunofluorescence()));
        assayOrig.setMassSpec(convertToBoolean(eform.getMassSpectrometry()));
        assayOrig.setMultiplexSpec(convertToBoolean(eform.getMultiplexAssay()));
        assayOrig.setOther(convertToBoolean(eform.getOther()));
        assayOrig.setPcr(convertToBoolean(eform.getPCR()));
        assayOrig.setDescription(eform.getOtherAssayTypeDetail());
        assayOrig.setCulture(convertToBoolean(eform.getCulturesAssay()));
        assayOrig.setMlpa(convertToBoolean(eform.getMlpaAssay()));
        assayOrig.setNextGen(convertToBoolean(eform.getNextGenAssay()));

        return assayOrig;
    }

}
