export interface PersonOrigDto {
  id?: number;
  updtUser?: string;
  updtTime?: string;
  type?: string;
  lanId?: string;
  name: string;
  email?: string;
  phone?: string;
  laboratory?: string;
  division?: string;
  otherType?: string;
  otherSite?: string;
  site?: string;
}

export interface FormOrigDto {
  id?: number;
  updtUser?: string;
  updtTime?: string;
  trackingNumber: string;
  submittedDt: string;
  propSubDt: string;
  testName: string;
  productUse?: string;
  productUseDesc?: string;
  kitURL?: string;
  kitLinked: boolean;
  kitAttached: boolean;
  kitMailed: boolean;
  haveSOP: boolean;
  sopURL?: string;
  sopLinked: boolean;
  sopAttached: boolean;
  sopMailed: boolean;
  analytes?: string;
  thirdPartyRights: boolean;
  methodAssay?: string;
  diseaseCondition?: string;
  haveKit: boolean;
  type?: string;
  attachments?: string;
  version?: string;
}

export interface RequestOrigDto {
  id?: number;
  updtUser?: string;
  updtTime?: string;
  interpretations?: string;
  pcrBasedTest: boolean;
  luminexPlatform: boolean;
  samplePrep?: string;
  diseaseClinApps?: string;
  profTestingPlan?: string;
  techPlatform?: string;
  offeredToExClients: boolean;
  sentOutsideMayo: boolean;
  propGoliveDt?: string;
  modstoExistingTest: boolean;
  modDesc?: string;
  testCode?: string;
  screeningTest: boolean;
  reflexTest: boolean;
  partOfPanel: boolean;
  notApplicable: boolean;
  validationIP: boolean;
  prelimFormSubmitted: boolean;
  mlpaBasedTest: boolean;
  rtuUpdate: boolean;
  regulatoryClassification: boolean;
  prioritized: boolean;
  prioritizationDesc?: string;
  listITReq: boolean;
  sharedIDTest: boolean;
  reportingName?: string;
  testID?: string;
  publishedName?: string;
  secondTestID?: string;
  originalLocation?: string;
  otherLocation?: string;
  testModifications: boolean;
  modifications?: string;
  referenceLab: boolean;
  referenceLabDes?: string;
  dlmp: boolean;
  annualVolume?: string;
  nppaaml: boolean;
  fdaApproved?: 'Y' | 'N' | 'U' | null;
  fdaInstruction: boolean;
  instructionModification?: string;
  panelTest: boolean;
  panelTestDetails?: string;
  currentReportingName?: string;
  currentTestID?: string;
  currentPublishedName?: string;
  currentSecondTestID?: string;
  additionalChanges?: string;
  labDevTest: boolean;
  preTrackingNumber?: string;
  inventionDisclosure: boolean;
  reagentsAvailability?: 'Y' | 'N' | 'U' | null;
  reagentInAlreadyImplementedTest?: 'Y' | 'N' | 'U' | null;
  reagentsList?: string;
  reagentsDesc?: string;
  existingRtuNbr?: string;
}

export interface AssayOrigDto {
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

export interface PlatformsOrigDto {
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

export interface QuestionDto {
  question: string;
  answer: string;
}

export interface RocheRoyaltyChecklistDto {
  category: string;
  label: string;
  answer: string;
}

export interface RequestOrigFormDto {
  selectedFormType: 'rtu' | 'original';
  formOrig: FormOrigDto;
  requestOrig: RequestOrigDto;
  assayOrig: AssayOrigDto;
  platformsOrig: PlatformsOrigDto;
  consultant: PersonOrigDto;
  consultant2?: PersonOrigDto | null;
  submitter: PersonOrigDto;
  additionalContact: PersonOrigDto;
  liaisonSub: PersonOrigDto;
  rrChklistVw: RocheRoyaltyChecklistDto[];
}