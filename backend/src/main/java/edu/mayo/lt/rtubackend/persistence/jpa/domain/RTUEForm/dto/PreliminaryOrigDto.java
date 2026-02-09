package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PreliminaryOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link PreliminaryOrig}
 */
@Value
public class PreliminaryOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    String propEffort;
    @NotNull
    Boolean othersOfferingTest;
}
