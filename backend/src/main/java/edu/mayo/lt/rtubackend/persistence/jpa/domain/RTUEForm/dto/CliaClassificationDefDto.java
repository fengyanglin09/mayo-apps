package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.CliaClassificationDef;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link CliaClassificationDef}
 */
@Value
public class CliaClassificationDefDto implements Serializable {
    Long id;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
    Boolean active;
    @Size(max = 100)
    String classification;

    public static CliaClassificationDefDto fromEntity(CliaClassificationDef entity) {
        if (entity == null) return null;
        return new CliaClassificationDefDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getClassification()
        );
    }

    public static CliaClassificationDef toEntity(CliaClassificationDefDto dto) {
        if (dto == null) return null;
        CliaClassificationDef entity = new CliaClassificationDef();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setClassification(dto.getClassification());
        return entity;
    }
}
