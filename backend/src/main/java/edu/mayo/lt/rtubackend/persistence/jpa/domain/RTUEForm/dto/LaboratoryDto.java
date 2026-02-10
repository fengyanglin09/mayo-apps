package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Laboratory;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Laboratory}
 */
@Value
public class LaboratoryDto implements Serializable {
    Long id;
    DivisionDto division;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    Boolean active;
    @Size(max = 100)
    String name;

    public static LaboratoryDto fromEntity(Laboratory entity) {
        if (entity == null) return null;
        return new LaboratoryDto(
            entity.getId(),
            DivisionDto.fromEntity(entity.getDivision()),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getName()
        );
    }

    public static Laboratory toEntity(LaboratoryDto dto) {
        if (dto == null) return null;
        Laboratory entity = new Laboratory();
        entity.setId(dto.getId());
        entity.setDivision(DivisionDto.toEntity(dto.getDivision()));
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setName(dto.getName());
        return entity;
    }
}
