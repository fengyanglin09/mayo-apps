package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import java.util.List;

public record RequestOrigFormDto(
        String selectedFormType,
        FormOrigDto formOrig,
        RequestOrigDto requestOrig,
        AssayOrigDto assayOrig,
        PlatformsOrigDto platformsOrig,
        PersonOrigDto consultant,
        PersonOrigDto consultant2,
        PersonOrigDto submitter,
        PersonOrigDto additionalContact,
        PersonOrigDto liaisonSub,
        List<OriginalFormRocheRoyaltyChecklistDto> rrChklistVw
) {
}