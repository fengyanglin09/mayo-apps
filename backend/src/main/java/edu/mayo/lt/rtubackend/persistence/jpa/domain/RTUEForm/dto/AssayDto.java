package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Assay;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.AssayOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.Set;

/**
 * DTO for {@link Assay}
 */
@Value
public class AssayDto implements Serializable {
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
    Set<RequestDto> requests;

    public static AssayDto fromEntity(Assay entity) {
        if (entity == null) {
            return null;
        }

        return new AssayDto(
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
                entity.getNextGen(),
                null
        );
    }
    
    
        public static Assay assayOrigToAssay(AssayOrig assayOrig){
            Assay assay = new Assay();
            assay.setUpdtUser(assayOrig.getUpdtUser());
            assay.setCghArray(assayOrig.getCghArray());
            assay.setCulture(assayOrig.getCulture());
            assay.setCish(assayOrig.getCish());
            assay.setDnaSeq(assayOrig.getDnaSeq());
            assay.setElisa(assayOrig.getElisa());
            assay.setEnzymaticAssay(assayOrig.getEnzymaticAssay());
            assay.setFish(assayOrig.getFish());
            assay.setFlowCytometry(assayOrig.getFlowCytometry());
            assay.setGenotyping(assayOrig.getGenotyping());
            assay.setHplc(assayOrig.getHplc());
            assay.setImmunoassay(assayOrig.getImmunoassay());
            assay.setImmunoFl(assayOrig.getImmunoFl());
            assay.setMassSpec(assayOrig.getMassSpec());
            assay.setMlpa(assayOrig.getMlpa());
            assay.setMultiplexSpec(assayOrig.getMultiplexSpec());
            assay.setPcr(assayOrig.getPcr());
            assay.setNextGen(assayOrig.getNextGen());
            assay.setOther(assayOrig.getOther());
            assay.setDescription(assayOrig.getDescription());
            return assay;
        }
    
}
