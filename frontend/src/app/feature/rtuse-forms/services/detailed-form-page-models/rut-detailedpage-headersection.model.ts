// ...existing code...

export interface MergedRtuFormDto {
  rtuTrackNumber: string | null;
}

export interface RtuHeaderSectionDto {
  formId: number | null;
  submissionInfoTestName: string | null;
  submissionInfoSubmittedDate: Date | null;
  submissionInfoCompletionDate: Date | null;
  primaryConsultantLanId: string | null;
  primaryConsultantName: string | null;
  primaryConsultantPhone: string | null;
  primaryConsultantEmail: string | null;
  primaryConsultantSite: string | null;
  primaryConsultantDivision: string | null;
  primaryConsultantLaboratory: string | null;
  additionalContactLanId: string | null;
  additionalContactJobTitle: string | null;
  additionalContactName: string | null;
  additionalContactPhone: string | null;
  additionalContactEmail: string | null;
  liaisonAssignedLanId: string | null;
  liaisonAssignedName: string | null;
  liaisonAssignedPhone: string | null;
  liaisonAssignedEmail: string | null;
  mergedRtuFormList: MergedRtuFormDto[];
}

// ...existing code...
