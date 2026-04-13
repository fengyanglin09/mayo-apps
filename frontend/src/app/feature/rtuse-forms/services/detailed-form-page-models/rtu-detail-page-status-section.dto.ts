export interface RtuDetailPageStatusSectionDto {
  rtuPhaseId?: number;
  rtuPhaseOptions?: RtuPhaseOptionDto[];
  phaseDesc?: string; // Other Active Phase
  finalDispositionDate?: Date;
  licensingCompletionDate?: Date;
  licensingManagerPersonId?: number;
  licensingManagerLanId?: string;
  licensingManagerName?: string;
  licensingManagerPhone?: string;
  licensingManagerEmail?: string;
  secondLicensingManagerPersonId?: number;
  secondLicensingManagerLanId?: string;
  secondLicensingManagerName?: string;
  secondLicensingManagerPhone?: string;
  secondLicensingManagerEmail?: string;
  statusNote?: string;
  relatedSearch?: string;
}

export interface RtuPhaseOptionDto {
  id?: number;
  phaseName?: string;
}

export interface RtuDetailPagePhaseHistoryDto {
  id?: number;
  statusId?: number;
  phaseName?: string;
  updtUser?: string;
  updtTime?: string;
  phaseDesc?: string;
}
