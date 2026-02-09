package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Division;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Division}
 */
@Value
public class DivisionDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    Boolean active;
    @Size(max = 100)
    String name;
    Long regulatoryUserId;
    SiteDto site;

    public static DivisionDto fromEntity(Division entity) {
        if (entity == null) return null;
        return new DivisionDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getName(),
            entity.getRegulatoryUserId(),
            SiteDto.fromEntity(entity.getSite())
        );
    }

    public static Division toEntity(DivisionDto dto) {
        if (dto == null) return null;
        Division entity = new Division();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setName(dto.getName());
        entity.setRegulatoryUserId(dto.getRegulatoryUserId());
        entity.setSite(SiteDto.toEntity(dto.getSite()));
        return entity;
    }
}
