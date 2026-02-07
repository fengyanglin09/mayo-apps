package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Assay;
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
}
