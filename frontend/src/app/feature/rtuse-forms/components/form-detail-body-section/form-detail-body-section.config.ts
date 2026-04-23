import {RtuDetailPageBodySectionDto} from '../../services/detailed-form-page-models/rtu-detail-page-body-section.dto';

export function normalizeFormVersion(version?: string | null): string {
  return version?.trim() ?? '';
}

export function isV1FormVersion(version?: string | null): boolean {
  return normalizeFormVersion(version) === 'v1';
}

export function isEmptyFormVersion(version?: string | null): boolean {
  return normalizeFormVersion(version).length === 0;
}

export interface QuestionRowConfig {
  code?: string;
  fallbackLabel: string | ((data: RtuDetailPageBodySectionDto) => string);
  include?: (data: RtuDetailPageBodySectionDto) => boolean;
  value: (data: RtuDetailPageBodySectionDto) => string;
}

export interface DesignPlanPromptConfig {
  code?: string;
  fallbackLabel: string;
}

type AssayKey = keyof NonNullable<RtuDetailPageBodySectionDto['assay']>;
type PlatformKey = keyof NonNullable<RtuDetailPageBodySectionDto['platform']>;

export const ASSAY_LABELS: Array<{key: AssayKey; label: string}> = [
  {key: 'cghArray', label: 'CGH Array'},
  {key: 'cish', label: 'CISH'},
  {key: 'culture', label: 'Culture'},
  {key: 'dnaSeq', label: 'DNA Sequencing'},
  {key: 'elisa', label: 'ELISA'},
  {key: 'enzymaticAssay', label: 'Enzymatic Assay'},
  {key: 'fish', label: 'FISH'},
  {key: 'flowCytometry', label: 'Flow Cytometry'},
  {key: 'genotyping', label: 'Genotyping'},
  {key: 'hplc', label: 'HPLC'},
  {key: 'immunoassay', label: 'Immunoassay'},
  {key: 'immunoFl', label: 'Immunofluorescence'},
  {key: 'massSpec', label: 'Mass Spectrometry'},
  {key: 'mlpa', label: 'MLPA'},
  {key: 'multiplexSpec', label: 'Multiplex Assay'},
  {key: 'nextGen', label: 'Next Generation'},
  {key: 'pcr', label: 'PCR'}
];

export const PLATFORM_LABELS: Array<{key: PlatformKey; label: string}> = [
  {key: 'luminex', label: 'Luminex platform'},
  {key: 'nucleicAcids', label: 'Locked Nucleic Acids'},
  {key: 'clickIt', label: 'Click It chemistry'},
  {key: 'enzymatic', label: 'Enzymatic or RNA Fusion probes'},
  {key: 'bridged', label: 'Bridged nucleic acids'},
  {key: 'trackerSys', label: 'Cell Tracker or I tracker systems'},
  {key: 'prolongGold', label: 'Prolong Gold reagent'},
  {key: 'bioprdictive', label: 'Biopredictive software'},
  {key: 'none', label: 'None Apply'}
];

export const PLANNED_USE_LABELS = [
  {include: (data: RtuDetailPageBodySectionDto) => data.request.screeningTest, label: 'Screening Test'},
  {include: (data: RtuDetailPageBodySectionDto) => data.request.reflexTest, label: 'Reflex Test'},
  {include: (data: RtuDetailPageBodySectionDto) => data.request.partOfPanel, label: 'Part of Panel'},
  {include: (data: RtuDetailPageBodySectionDto) => data.request.notApplicable, label: 'Not Applicable'}
];

export const BODY_QUESTION_CONFIG: QuestionRowConfig[] = [
  {
    fallbackLabel: 'Describe reagents or kits',
    include: (data) => isV1FormVersion(data.form.version),
    value: (data) => data.request.reagentsDesc ?? ''
  },
  {
    fallbackLabel: 'Are you aware of any potential third-party rights? If you do not know, please do not initiate a search for this information on your own',
    value: (data) => data.form.thirdPartyRights ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Does this test contain IP or patentable material that needs to be reviewed by patent liaison group before NYS submission?',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.validationIP ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Was a preliminary search form submitted?',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.prelimFormSubmitted ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'PRE Tracking Number',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.preTrackingNumber ?? ''
  },
  {
    fallbackLabel: 'Has an invention disclosure form been submitted to Business Development related to this test?',
    value: (data) => data.request.inventionDisclosure ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is test currently referred to another reference lab?',
    value: (data) => data.request.sentOutsideMayo ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Referral Lab',
    value: (data) => data.request.referenceLabDes ?? ''
  },
  {
    fallbackLabel: 'Will this test be offered to external clients?',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.offeredToExClients ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this a PCR-based test?',
    value: (data) => data.request.pcrBasedTest ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this an MLPA-based test?',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.mlpaBasedTest ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this an RTU Update only?',
    include: (data) => data.request.rtuUpdate,
    value: (data) => data.request.rtuUpdate ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this a regulatory classification only?',
    include: (data) => data.request.regulatoryClassification,
    value: (data) => data.request.regulatoryClassification ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this request for an RTU # to fulfill the LISTIT requirement only?',
    include: (data) => isEmptyFormVersion(data.form.version),
    value: (data) => data.request.listITReq ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Is this a shared ID test (ex. Equivalent, cloned test)?',
    value: (data) => data.request.sharedIDTest ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'Reporting Name',
    value: (data) => data.request.reportingName ?? ''
  },
  {
    fallbackLabel: 'Test ID',
    value: (data) => data.request.testID ?? ''
  },
  {
    fallbackLabel: 'Published Name',
    value: (data) => data.request.publishedName ?? ''
  },
  {
    fallbackLabel: 'Second Test ID',
    value: (data) => data.request.secondTestID ?? ''
  },
  {
    fallbackLabel: 'Original Location',
    value: (data) => data.request.originalLocation ?? ''
  },
  {
    fallbackLabel: 'Are there any modifications to the existing shared I.D. test? (ex. Billing, new location, etc.)',
    value: (data) => data.request.testModifications ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'What are the modifications to the test',
    value: (data) => data.request.modifications ?? ''
  },
  {
    fallbackLabel: 'Is this an FDA approved test?',
    value: (data) => data.request.fdaApproved === 'Y' ? 'Yes' : data.request.fdaApproved === 'N' ? 'No' : 'Unknown'
  },
  {
    fallbackLabel: 'If you are not following the printed instructions exactly as written and intended for use in the FDA approved kit insert, please explain those changes',
    include: (data) => data.request.fdaApproved === 'Y' && !!data.request.fdaApprovedKitInsert,
    value: (data) => data.request.fdaApprovedKitInsert ?? ''
  },
  {
    fallbackLabel: 'Is the test used per Manufacturer’s instructions',
    include: (data) => !data.request.fdaInstruction,
    value: (data) => data.request.fdaInstruction ? 'Yes' : 'No'
  },
  {
    fallbackLabel: 'What is the modification to the test or how is it used off label?',
    include: (data) => !data.request.fdaInstruction,
    value: (data) => data.request.instructionModification ?? ''
  },
  {
    fallbackLabel: (data) => isV1FormVersion(data.form.version)
      ? 'Is this test for Next Generation Sequencing (NGS), Whole Genome Sequencing (WGS), or Whole Exome Sequencing (WES) or FISH?'
      : 'Is this gene included or intended to be included in a panel(ex. Next gen or whole genome)?',
    value: (data) => data.request.panelTest ? 'Yes' : 'No'
  },
  {
    fallbackLabel: (data) => isV1FormVersion(data.form.version)
      ? 'If this test is part of a panel or contains a sub-panel please describe the panel or sub-panels below or attach a word or excel document if available.'
      : 'Additional panel test details and text box response',
    value: (data) => data.request.panelTestDetails ?? ''
  }
];

export const DESIGN_PLAN_CONFIG: DesignPlanPromptConfig[] = [
  {
    code: 'TERM_AND_ABBREV',
    fallbackLabel: 'Terms and Abbreviations - Please explain any special terms used and describe all abbreviations/acronyms used.'
  },
  {
    code: 'SPECIMEN_TYPE',
    fallbackLabel: 'Specimen Type(s) - Please list all specimen types that will be used for the test.'
  },
  {
    code: 'SYSTEM_PLATFORM',
    fallbackLabel: 'Systems/Platforms - Please describe all platforms that will be used.'
  },
  {
    code: 'PROTOCOLS',
    fallbackLabel: 'Protocols - Please include protocols for all steps of the test.'
  },
  {
    code: 'REAGENTS_SUPPLIES',
    fallbackLabel: 'Reagents/Supplies - Please list reagents and supplies, be sure to attach product inserts.'
  },
  {
    code: 'INSTRUMENTS_SOFTWARE',
    fallbackLabel: 'Instruments/Software - Please list all instruments and software, including those used for data analysis.'
  }
];