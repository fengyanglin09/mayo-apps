package edu.mayo.lt.rtubackend.api.dto;

public record RtuDetailPagePhaseHistoryDto(
        Long id,
        Long statusId,
        String phaseName,
        String updtUser,
        String updtTime,
        String phaseDesc
) {
}
