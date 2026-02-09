package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Phase;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Phase}
 */
@Value
public class PhaseDto implements Serializable {
    Long id;
    StatusDto statusid;
    PhaseDefDto phaseDefid;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 100)
    String phaseDesc;
}
