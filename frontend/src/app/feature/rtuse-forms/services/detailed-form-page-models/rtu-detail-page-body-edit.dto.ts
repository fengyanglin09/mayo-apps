import {RTUQuestionDto} from './rtu-question-dto.model';

export interface RtuDetailPageBodyEditAssayDto {
  cghArray: boolean;
  cish: boolean;
  culture: boolean;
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
  mlpa: boolean;
  multiplexSpec: boolean;
  nextGen: boolean;
  pcr: boolean;
  other: boolean;
  description?: string | null;
}

export interface RtuDetailPageBodyEditPlatformDto {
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

export interface RtuDetailPageBodyEditRocheRoyaltyChecklistItemDto {
  id?: number | null;
  rocheRoyaltyDefId?: number | null;
  category?: string | null;
  label?: string | null;
  type?: string | null;
  textValue?: string | null;
}

export interface RtuDetailPageBodyEditDto {
  formVersion?: string | null;
  specialRTURequest: boolean;
  prioritization: boolean;
  prioritizationDesc?: string | null;
  modstoExistingTest: boolean;
  currentReportingName?: string | null;
  currentTestID?: string | null;
  currentPublishedName?: string | null;
  currentSecondTestID?: string | null;
  existingRtuNbr?: string | null;
  additionalChanges?: string | null;
  haveKit: boolean;
  haveSop: boolean;
  thirdPartyRights: boolean;
  diseaseClinApps?: string | null;
  reagentsList?: string | null;
  reagentsDesc?: string | null;
  analytes?: string | null;
  assay: RtuDetailPageBodyEditAssayDto;
  platform: RtuDetailPageBodyEditPlatformDto;
  samplePrep?: string | null;
  luminexPlatform: boolean;
  techPlatform?: string | null;
  interpretations?: string | null;
  screeningTest: boolean;
  reflexTest: boolean;
  partOfPanel: boolean;
  notApplicable: boolean;
  validationIP: boolean;
  prelimFormSubmitted: boolean;
  preTrackingNumber?: string | null;
  inventionDisclosure: boolean;
  sentOutsideMayo: boolean;
  referenceLabDes?: string | null;
  offeredToExClients: boolean;
  pcrBasedTest: boolean;
  mlpaBasedTest: boolean;
  rtuUpdate: boolean;
  regulatoryClassification: boolean;
  listITReq: boolean;
  sharedIDTest: boolean;
  reportingName?: string | null;
  testID?: string | null;
  publishedName?: string | null;
  secondTestID?: string | null;
  originalLocation?: string | null;
  testModifications: boolean;
  modifications?: string | null;
  fdaApproved?: string | null;
  fdaApprovedKitInsert?: string | null;
  fdaInstruction: boolean;
  instructionModification?: string | null;
  panelTest: boolean;
  panelTestDetails?: string | null;
  applyRocheRoyalty: boolean;
  rocheRoyaltyNotes?: string | null;
  termAndAbbrev?: string | null;
  specimenType?: string | null;
  systemPlatform?: string | null;
  protocols?: string | null;
  reagentsSupplies?: string | null;
  instrumentsSoftware?: string | null;
  rocheRoyaltyChecklist: RtuDetailPageBodyEditRocheRoyaltyChecklistItemDto[];
  rtuQuestions: RTUQuestionDto[];
}