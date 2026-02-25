package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RTUQuestion;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link RTUQuestion}
 */
@Value
public class RTUQuestionDto implements Serializable {
    Long id;
    @Size(max = 100)
    String code;
    @Size(max = 100)
    String section;
    Integer questionOrder;
    @Size(max = 1000)
    String question;
    @Size(max = 1000)
    String quesType;
    @Size(max = 1000)
    String typeContent;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
    Boolean active;

    public static RTUQuestionDto fromEntity(RTUQuestion entity) {
        if (entity == null) return null;
        return new RTUQuestionDto(
            entity.getId(),
            entity.getCode(),
            entity.getSection(),
            entity.getQuestionOrder(),
            entity.getQuestion(),
            entity.getQuesType(),
            entity.getTypeContent(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive()
        );
    }

    public static RTUQuestion toEntity(RTUQuestionDto dto) {
        if (dto == null) return null;
        RTUQuestion entity = new RTUQuestion();
        entity.setId(dto.getId());
        entity.setCode(dto.getCode());
        entity.setSection(dto.getSection());
        entity.setQuestionOrder(dto.getQuestionOrder());
        entity.setQuestion(dto.getQuestion());
        entity.setQuesType(dto.getQuesType());
        entity.setTypeContent(dto.getTypeContent());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        return entity;
    }
}
