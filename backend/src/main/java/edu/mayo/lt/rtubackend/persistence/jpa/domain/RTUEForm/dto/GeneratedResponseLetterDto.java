package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.GeneratedResponseLetter;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link GeneratedResponseLetter}
 */
@Value
public class GeneratedResponseLetterDto implements Serializable {
    Long id;
    Long formId;
    Long responseLetterId;
    String letterText;
    String updtUser;
    Instant updtTime;

    public static GeneratedResponseLetterDto fromEntity(GeneratedResponseLetter entity) {
        if (entity == null) return null;

        return new GeneratedResponseLetterDto(
                entity.getId(),
                entity.getForm() != null ? entity.getForm().getId() : null,
                entity.getResponseLetter() != null ? entity.getResponseLetter().getId() : null,
                entity.getLetterText(),
                entity.getUpdtUser(),
                entity.getUpdtTime()
        );
    }

    public GeneratedResponseLetter toEntity() {
        GeneratedResponseLetter entity = new GeneratedResponseLetter();
        entity.setId(this.id);
        entity.setLetterText(this.letterText);
        entity.setUpdtUser(this.updtUser);
        entity.setUpdtTime(this.updtTime);
        return entity;
    }
}