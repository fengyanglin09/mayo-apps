package edu.mayo.lt.rtubackend.api.dto;


import lombok.Builder;

@Builder(toBuilder = true)
public record RtuDetailPagePhaseHistoryDto(
        Long id,
        Long statusId,
        String phaseName,
        String updtUser,
        String updtTime,
        String phaseDesc
) {
}
