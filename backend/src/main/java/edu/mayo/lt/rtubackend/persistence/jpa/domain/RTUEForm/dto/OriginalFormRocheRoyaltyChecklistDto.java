package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;

@Value
public class OriginalFormRocheRoyaltyChecklistDto implements Serializable {
        @Size(max = 255)
        String category;
        @Size(max = 1000)
        String label;
        @Size(max = 4000)
        String answer;
}