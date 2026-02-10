package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Status;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Status}
 */
@Value
public class StatusDto implements Serializable {
    Long id;
    PriorityDto priority;
    Long userId;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    Instant finalDispDt;
    Instant licensingCompletionDt;
    String notes;
    Instant vfyTestImplDt;
}
