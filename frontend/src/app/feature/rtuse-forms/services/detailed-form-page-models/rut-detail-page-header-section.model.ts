// ...existing code...

export interface MergedRtuFormDto {
  rtuTrackNumber: string | null;
}

export interface RtuDetailPageHeaderSectionDto {
  formId: number;
  submissionInfoTestName: string | null;
  submissionInfoSubmittedDate: Date | null;
  submissionInfoCompletionDate: Date | null;
  primaryConsultantPersonId: number;
  primaryConsultantLanId: string | null;
  primaryConsultantName: string | null;
  primaryConsultantPhone: string | null;
  primaryConsultantEmail: string | null;
  primaryConsultantSiteId: number | null;
  primaryConsultantDivisionId: number | null;
  primaryConsultantLaboratoryId: number | null;
  additionalContactPersonId: number;
  additionalContactLanId: string | null;
  additionalContactJobTitle: string | null;
  additionalContactName: string | null;
  additionalContactPhone: string | null;
  additionalContactEmail: string | null;
  liaisonAssignedLanId: string | null;
  liaisonAssignedName: string | null;
  liaisonAssignedPhone: string | null;
  liaisonAssignedEmail: string | null;
  liaisonAssignedPersonId: string | null;
  mergedRtuFormList: MergedRtuFormDto[];
}

// ...existing code...
