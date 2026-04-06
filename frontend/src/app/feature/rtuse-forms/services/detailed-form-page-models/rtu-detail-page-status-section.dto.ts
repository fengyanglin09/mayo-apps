export interface RtuDetailPageStatusSectionDto {
  rtuPhase?: RtuPhaseOptionDto;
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
  id: number;
  phaseName: string;
}
