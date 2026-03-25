package edu.mayo.lt.rtubackend.api.dto;

import java.util.List;

public record RtuHeaderSectionDto(
    Long formId,
    String submissionInfoTestName,
    String submissionInfoSubmittedDate,
    String submissionInfoCompletionDate,
    Long primaryConsultantPersonId,
    String primaryConsultantLanId,
    String primaryConsultantName,
    String primaryConsultantPhone,
    String primaryConsultantEmail,
    String primaryConsultantSite,
    String primaryConsultantDivision,
    String primaryConsultantLaboratory,
    Long additionalContactPersonId,
    String additionalContactLanId,
    String additionalContactJobTitle,
    String additionalContactName,
    String additionalContactPhone,
    String additionalContactEmail,
    Long liaisonAssignedPersonId,
    String liaisonAssignedLanId,
    String liaisonAssignedName,
    String liaisonAssignedPhone,
    String liaisonAssignedEmail,
    List<MergedRtuFormDto> mergedRtuFormList
) {
    public static record MergedRtuFormDto(String rtuTrackNumber) {}
}
