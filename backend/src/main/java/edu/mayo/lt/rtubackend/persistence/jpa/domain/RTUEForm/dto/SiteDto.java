package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Site;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Site}
 */
@Value
public class SiteDto implements Serializable {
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
    @NotNull
    Boolean divisionAndLaboratorySupport;
    Integer siteOrder;

    public static SiteDto fromEntity(Site entity) {
        if (entity == null) return null;
        return new SiteDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getName(),
            entity.getDivisionAndLaboratorySupport(),
            entity.getSiteOrder()
        );
    }

    public static Site toEntity(SiteDto dto) {
        if (dto == null) return null;
        Site entity = new Site();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setName(dto.getName());
        entity.setDivisionAndLaboratorySupport(dto.getDivisionAndLaboratorySupport());
        entity.setSiteOrder(dto.getSiteOrder());
        return entity;
    }
}
