package edu.mayo.lt.rtubackend.api.dto;

import java.time.LocalDateTime;
import java.util.List;

public record RtuDetailPageStatusSectionDto(
        RtuPhaseOptionDto rtuPhase,
        List<RtuPhaseOptionDto> rtuPhaseOptions,
        String phaseDesc, // Other Active Phase
        String finalDispositionDate,
        String licensingCompletionDate,
        Long licensingManagerPersonId,
        String licensingManagerLanId,
        String licensingManagerName,
        String licensingManagerPhone,
        String licensingManagerEmail,
        Long secondLicensingManagerPersonId,
        String secondLicensingManagerLanId,
        String secondLicensingManagerName,
        String secondLicensingManagerPhone,
        String secondLicensingManagerEmail,
        String statusNote,
        String relatedSearch
) {

    public static record RtuPhaseOptionDto(Long id, String phaseName){}

}
