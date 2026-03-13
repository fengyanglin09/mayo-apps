package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ResponseLetter;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link ResponseLetter}
 */
@Value
public class ResponseLetterDto implements Serializable {
    Long id;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
    @Size(max = 255)
    String name;
    @Size(max = 100)
    String template;
    Boolean active;
    String templateTxt;

    public static ResponseLetterDto fromEntity(ResponseLetter entity) {
        if (entity == null) return null;
        return new ResponseLetterDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getName(),
            entity.getTemplate(),
            entity.getActive(),
            entity.getTemplateTxt()
        );
    }

    public ResponseLetter toEntity() {
        ResponseLetter entity = new ResponseLetter();
        entity.setId(this.id);
        entity.setUpdtUser(this.updtUser);
        entity.setUpdtTime(this.updtTime);
        entity.setName(this.name);
        entity.setTemplate(this.template);
        entity.setActive(this.active);
        entity.setTemplateTxt(this.templateTxt);
        return entity;
    }
}
