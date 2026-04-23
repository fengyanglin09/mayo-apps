import {LinkDto} from './link-dto.model';
import {RequestDto} from './request-dto.model';
import {RTUQuestionDto} from './rtu-question-dto.model';

export interface StatusDto {
  id?: number | null;
}

export interface FormDto {
  id: number | null;
  status?: StatusDto | null;
  request: RequestDto;
  updtUser?: string;
  updtTime?: string;
  trackingNumber?: string;
  submittedDt?: string;
  propSubDt?: string;
  testName?: string;
  productUseDesc?: string;
  kitLinked: boolean;
  kitAttached: boolean;
  kitMailed: boolean;
  haveSop: boolean;
  sopLinked: boolean;
  sopAttached: boolean;
  sopMailed: boolean;
  analytes?: string;
  thirdPartyRights: boolean;
  regulatoryAssigned?: boolean | null;
  methodAssay?: string;
  diseaseCondition?: string;
  haveKit: boolean;
  type?: string;
  attachments?: string;
  version?: string;
}

export interface AssayDto {
  id?: number | null;
  updtUser?: string;
  updtTime?: string;
  cghArray: boolean;
  cish: boolean;
  dnaSeq: boolean;
  elisa: boolean;
  enzymaticAssay: boolean;
  fish: boolean;
  flowCytometry: boolean;
  genotyping: boolean;
  hplc: boolean;
  immunoassay: boolean;
  immunoFl: boolean;
  massSpec: boolean;
  multiplexSpec: boolean;
  pcr: boolean;
  other: boolean;
  description?: string;
  culture: boolean;
  mlpa: boolean;
  nextGen: boolean;
}

export interface PlatformDto {
  id?: number | null;
  updtUser?: string;
  updtTime?: string;
  luminex: boolean;
  nucleicAcids: boolean;
  clickIt: boolean;
  enzymatic: boolean;
  bridged: boolean;
  trackerSys: boolean;
  prolongGold: boolean;
  bioprdictive: boolean;
  none: boolean;
}

export interface RocheRoyaltyChecklistItemDto {
  category?: string | null;
  label?: string | null;
  answer?: string | null;
}

export interface RtuDetailPageBodySectionDto {
  form: FormDto;
  request: RequestDto;
  assay?: AssayDto | null;
  platform?: PlatformDto | null;
  productUse?: string | null;
  links: LinkDto[];
  rtuQuestions: RTUQuestionDto[];
  rocheRoyaltyChecklist: RocheRoyaltyChecklistItemDto[];
}