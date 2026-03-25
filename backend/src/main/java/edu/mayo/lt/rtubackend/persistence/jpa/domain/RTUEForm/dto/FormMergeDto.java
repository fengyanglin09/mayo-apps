package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormMerge;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link FormMerge}
 */
@Value
public class FormMergeDto implements Serializable {
    Long id;
    FormDto form;
    FormDto relatedForm;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
}
