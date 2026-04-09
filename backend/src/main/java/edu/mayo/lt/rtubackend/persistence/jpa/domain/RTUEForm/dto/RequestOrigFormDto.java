package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

@Value
public class RequestOrigFormDto implements Serializable {
        @Size(max = 20)
        String selectedFormType;
        FormOrigDto formOrig;
        RequestOrigDto requestOrig;
        AssayOrigDto assayOrig;
        PlatformsOrigDto platformsOrig;
        PersonOrigDto consultant;
        PersonOrigDto consultant2;
        PersonOrigDto submitter;
        PersonOrigDto additionalContact;
        PersonOrigDto liaisonSub;
        List<OriginalFormRocheRoyaltyChecklistDto> rrChklistVw;
}