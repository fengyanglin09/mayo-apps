package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.InstrumentClassificationDef;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link InstrumentClassificationDef}
 */
@Value
public class InstrumentClassificationDefDto implements Serializable {
    Long id;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
    Boolean active;
    @Size(max = 100)
    String classification;

    public static InstrumentClassificationDefDto fromEntity(InstrumentClassificationDef entity) {
        if (entity == null) return null;
        return new InstrumentClassificationDefDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getClassification()
        );
    }

    public static InstrumentClassificationDef toEntity(InstrumentClassificationDefDto dto) {
        if (dto == null) return null;
        InstrumentClassificationDef entity = new InstrumentClassificationDef();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setClassification(dto.getClassification());
        return entity;
    }
}
