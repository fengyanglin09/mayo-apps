package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Link;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Link}
 */
@Value
public class LinkDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 15)
    String type;
    @Size(max = 255)
    String link;


    public static final String TYPE_FORM = "Form";
    public static final String TYPE_STATUS = "Status";
    public static final String TYPE_REGULATORY = "Regulatory";
    public static final String TYPE_INFORMATION = "Information";

    public static LinkDto fromEntity(Link entity) {
        if (entity == null) return null;
        return new LinkDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getType(),
            entity.getLink()
        );
    }

    public static Link toEntity(LinkDto dto) {
        if (dto == null) return null;
        Link entity = new Link();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setType(dto.getType());
        entity.setLink(dto.getLink());
        return entity;
    }

}
