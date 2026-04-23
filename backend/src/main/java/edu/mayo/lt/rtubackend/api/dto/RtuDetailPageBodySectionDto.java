package edu.mayo.lt.rtubackend.api.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.*;

import java.util.List;

public record RtuDetailPageBodySectionDto(
        FormDto form,
        RequestDto request,
        AssayDto assay,
        PlatformDto platform,
        String productUse,
        List<LinkDto> links,
        List<RTUQuestionDto> rtuQuestions,
        List<RocheRoyaltyChecklistItemDto> rocheRoyaltyChecklist
) {
    public record RocheRoyaltyChecklistItemDto(
            String category,
            String label,
            String answer
    ) {
    }
}