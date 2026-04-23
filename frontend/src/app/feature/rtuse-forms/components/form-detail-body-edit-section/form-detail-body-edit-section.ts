import {CommonModule} from '@angular/common';
import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {FormArray, FormBuilder, ReactiveFormsModule, Validators} from '@angular/forms';
import {ActivatedRoute, Router} from '@angular/router';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {Button} from 'primeng/button';
import {CheckboxModule} from 'primeng/checkbox';
import {DividerModule} from 'primeng/divider';
import {InputText} from 'primeng/inputtext';
import {Textarea} from 'primeng/textarea';
import {DetailedFormPageService} from '../../services/detailed-form-page.service';
import {
  ASSAY_LABELS,
  DESIGN_PLAN_CONFIG,
  PLATFORM_LABELS,
  isEmptyFormVersion,
  isV1FormVersion,
  normalizeFormVersion
} from '../form-detail-body-section/form-detail-body-section.config';
import {RtuDetailPageBodyEditDto} from '../../services/detailed-form-page-models/rtu-detail-page-body-edit.dto';

interface PlannedUseOption {
  controlName: 'screeningTest' | 'reflexTest' | 'partOfPanel' | 'notApplicable';
  label: string;
}

interface DesignPlanField {
  controlName: 'termAndAbbrev' | 'specimenType' | 'systemPlatform' | 'protocols' | 'reagentsSupplies' | 'instrumentsSoftware';
  code: string;
  fallbackLabel: string;
}

interface QuestionSectionRow {
  label: string;
  controlName: string;
  type: 'boolean' | 'text' | 'multiline' | 'choice';
  options?: Array<{label: string; value: string | boolean}>;
  maxLength?: number;
  rows?: number;
  note?: string;
  include?: (component: FormDetailBodyEditSection) => boolean;
  disabled?: (component: FormDetailBodyEditSection) => boolean;
}

@UntilDestroy()
@Component({
  selector: 'app-form-detail-body-edit-section',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, Button, CheckboxModule, DividerModule, InputText, Textarea],
  templateUrl: './form-detail-body-edit-section.html',
  styleUrl: './form-detail-body-edit-section.css'
})
export class FormDetailBodyEditSection implements OnInit {
  loading = true;
  saving = false;
  formVersion: string | null = null;
  rtuQuestions = [] as RtuDetailPageBodyEditDto['rtuQuestions'];
  readonly form;

  readonly assayOptions = ASSAY_LABELS;
  readonly platformOptions = PLATFORM_LABELS;
  readonly plannedUseOptions: PlannedUseOption[] = [
    {controlName: 'screeningTest', label: 'Screening Test'},
    {controlName: 'reflexTest', label: 'Reflex Test'},
    {controlName: 'partOfPanel', label: 'Part of Panel'},
    {controlName: 'notApplicable', label: 'Not Applicable'}
  ];
  readonly designPlanFields: DesignPlanField[] = [
    {controlName: 'termAndAbbrev', code: DESIGN_PLAN_CONFIG[0].code!, fallbackLabel: DESIGN_PLAN_CONFIG[0].fallbackLabel},
    {controlName: 'specimenType', code: DESIGN_PLAN_CONFIG[1].code!, fallbackLabel: DESIGN_PLAN_CONFIG[1].fallbackLabel},
    {controlName: 'systemPlatform', code: DESIGN_PLAN_CONFIG[2].code!, fallbackLabel: DESIGN_PLAN_CONFIG[2].fallbackLabel},
    {controlName: 'protocols', code: DESIGN_PLAN_CONFIG[3].code!, fallbackLabel: DESIGN_PLAN_CONFIG[3].fallbackLabel},
    {controlName: 'reagentsSupplies', code: DESIGN_PLAN_CONFIG[4].code!, fallbackLabel: DESIGN_PLAN_CONFIG[4].fallbackLabel},
    {controlName: 'instrumentsSoftware', code: DESIGN_PLAN_CONFIG[5].code!, fallbackLabel: DESIGN_PLAN_CONFIG[5].fallbackLabel}
  ];
  constructor(
    private fb: FormBuilder,
    private route: ActivatedRoute,
    private router: Router,
    private detailedFormPageService: DetailedFormPageService,
    private changeDetectorRef: ChangeDetectorRef
  ) {
    this.form = this.buildForm();
  }

  ngOnInit(): void {
    this.route.parent?.paramMap.pipe(untilDestroyed(this)).subscribe((params) => {
      const trackId = params.get('trackId');
      if (!trackId) {
        this.loading = false;
        this.changeDetectorRef.detectChanges();
        return;
      }

      this.loading = true;
      this.detailedFormPageService.getDetailedFormBodyEditInfo(trackId)
        .pipe(untilDestroyed(this))
        .subscribe({
          next: (data) => {
            this.formVersion = normalizeFormVersion(data.formVersion) || null;
            this.rtuQuestions = data.rtuQuestions ?? [];
            this.patchForm(data);
            this.loading = false;
            this.changeDetectorRef.detectChanges();
          },
          error: () => {
            this.loading = false;
            this.changeDetectorRef.detectChanges();
          }
        });
    });
  }

  get isV1(): boolean {
    return isV1FormVersion(this.formVersion);
  }

  get isCurrentVersion(): boolean {
    return isEmptyFormVersion(this.formVersion);
  }

  get rocheRoyaltyChecklistArray(): FormArray {
    return this.form.get('rocheRoyaltyChecklist') as FormArray;
  }

  get questionSectionRows(): QuestionSectionRow[] {
    return [
      {
        label: 'List reagents used',
        controlName: 'reagentsList',
        type: 'multiline',
        rows: 4,
        maxLength: 1000,
        note: 'Maximum Characters Allowed: 1000',
        include: () => this.isV1
      },
      {
        label: 'Describe reagents or kits.',
        controlName: 'reagentsDesc',
        type: 'multiline',
        rows: 4,
        maxLength: 1000,
        note: 'Maximum Characters Allowed: 1000',
        include: () => this.isV1
      },
      {label: 'Are you aware of any potential third-party rights? If you do not know, please do not initiate a search for this information on your own', controlName: 'thirdPartyRights', type: 'boolean'},
      {label: 'Does this test contain IP or patentable material that needs to be reviewed by patent liaison group before NYS submission?', controlName: 'validationIP', type: 'boolean', include: () => this.isCurrentVersion},
      {label: 'Was a preliminary search form submitted?', controlName: 'prelimFormSubmitted', type: 'boolean', include: () => this.isCurrentVersion},
      {label: 'PRE Tracking Number', controlName: 'preTrackingNumber', type: 'text', include: () => this.isCurrentVersion},
      {label: 'Has an invention disclosure form been submitted to Business Development related to this test?', controlName: 'inventionDisclosure', type: 'boolean'},
      {label: 'Is test currently referred to another reference lab?', controlName: 'sentOutsideMayo', type: 'boolean'},
      {label: 'Referral Lab', controlName: 'referenceLabDes', type: 'multiline', rows: 4, maxLength: 500, note: 'Maximum Characters Allowed: 500'},
      {label: 'Will this test be offered to external clients?', controlName: 'offeredToExClients', type: 'boolean', include: () => this.isCurrentVersion},
      {label: 'Is this a PCR-based test?', controlName: 'pcrBasedTest', type: 'boolean'},
      {label: 'Is this an MLPA-based test?', controlName: 'mlpaBasedTest', type: 'boolean', include: () => this.isCurrentVersion},
      {label: 'Is this an RTU Update only?', controlName: 'rtuUpdate', type: 'boolean', include: () => this.form.controls.rtuUpdate.value, disabled: () => true, note: 'Legacy Question so unable to edit.'},
      {label: 'Is this a regulatory classification only?', controlName: 'regulatoryClassification', type: 'boolean', include: () => this.form.controls.regulatoryClassification.value, disabled: () => true, note: 'Legacy Question so unable to edit.'},
      {label: 'Is this request for an RTU # to fulfill the LISTIT requirement only?', controlName: 'listITReq', type: 'boolean', include: () => this.isCurrentVersion},
      {label: 'Is this a shared ID test (ex. Equivalent, cloned test)?', controlName: 'sharedIDTest', type: 'boolean'},
      {label: 'Reporting Name', controlName: 'reportingName', type: 'text'},
      {label: 'Test ID', controlName: 'testID', type: 'text'},
      {label: 'Published Name', controlName: 'publishedName', type: 'text'},
      {label: 'Second Test ID', controlName: 'secondTestID', type: 'text'},
      {label: 'Original Location', controlName: 'originalLocation', type: 'text'},
      {label: 'Are there any modifications to the existing shared I.D.test? (ex. Billing, new location, etc.)', controlName: 'testModifications', type: 'boolean'},
      {label: 'What are the modifications to the test', controlName: 'modifications', type: 'multiline', rows: 4, maxLength: 1000, note: 'Maximum Characters Allowed: 1000'},
      {
        label: 'Is this an FDA approved test?',
        controlName: 'fdaApproved',
        type: 'choice',
        options: [
          {label: 'Yes', value: 'Y'},
          {label: 'No', value: 'N'},
          {label: 'Unknown', value: 'U'}
        ]
      },
      {label: 'If you are not following the printed instructions exactly as written and intended for use in the FDA approved kit insert, please explain those changes', controlName: 'fdaApprovedKitInsert', type: 'multiline', rows: 4, maxLength: 1000, include: () => this.form.controls.fdaApproved.value === 'Y'},
      {label: 'Is the test used per Manufacturer\'s instructions?', controlName: 'fdaInstruction', type: 'boolean'},
      {label: 'What is the modification to the test or how is it used off label?', controlName: 'instructionModification', type: 'multiline', rows: 4, maxLength: 1000},
      {
        label: this.isV1
          ? 'Is this test for Next Generation Sequencing (NGS), Whole Genome Sequencing (WGS), or Whole Exome Sequencing (WES) or FISH?'
          : 'Is this gene included or intended to be included in a panel(ex. Next gen or whole genome)?',
        controlName: 'panelTest',
        type: 'boolean'
      },
      {
        label: this.isV1
          ? 'Note: If this test is part of a panel or contains a sub-panel please describe the panel or sub-panels below or attach a word or excel document if available.'
          : 'Additional panel test details and text box response',
        controlName: 'panelTestDetails',
        type: 'multiline',
        rows: 4,
        maxLength: 1000
      }
    ];
  }

  shouldIncludeQuestionRow(row: QuestionSectionRow): boolean {
    return row.include ? row.include(this) : true;
  }

  isQuestionRowDisabled(row: QuestionSectionRow): boolean {
    return row.disabled ? row.disabled(this) : false;
  }

  isRocheCategoryStart(index: number): boolean {
    const controls = this.rocheRoyaltyChecklistArray.controls;
    if (index === 0) {
      return true;
    }

    return controls[index - 1].value.category !== controls[index].value.category;
  }

  get modificationLabel(): string {
    return this.isV1
      ? 'Describe the correlated changes to the existing test (ex. Billing, new location, instructions, reagents, etc.)'
      : 'Describe any additions or changes to the existing test';
  }

  get sopLabel(): string {
    return this.isV1
      ? 'Do you have an SOP, design plan, verification plan for this test?'
      : 'Do you have an SOP, design plan, verification plan or publication for this test?';
  }

  resolvePromptLabel(code: string, fallbackLabel: string): string {
    return this.rtuQuestions.find((item) => item.code === code)?.question ?? fallbackLabel;
  }

  cancel(): void {
    this.router.navigate(['../'], {relativeTo: this.route});
  }

  submit(): void {
    if (this.form.invalid || this.saving) {
      this.form.markAllAsTouched();
      return;
    }

    const trackId = this.route.snapshot.parent?.paramMap.get('trackId');
    if (!trackId) {
      return;
    }

    this.saving = true;
    const payload = {
      ...this.form.getRawValue(),
      formVersion: this.formVersion,
      rtuQuestions: this.rtuQuestions
    } as RtuDetailPageBodyEditDto;

    this.detailedFormPageService.updateDetailedFormBodyEditInfo(payload, trackId)
      .pipe(untilDestroyed(this))
      .subscribe({
        next: () => {
          this.saving = false;
          this.router.navigate(['../'], {relativeTo: this.route});
        },
        error: () => {
          this.saving = false;
          this.changeDetectorRef.detectChanges();
        }
      });
  }

  private buildForm() {
    return this.fb.group({
      specialRTURequest: this.fb.nonNullable.control(false),
      prioritization: this.fb.nonNullable.control(false),
      prioritizationDesc: this.fb.control('', Validators.maxLength(1000)),
      modstoExistingTest: this.fb.nonNullable.control(false),
      currentReportingName: this.fb.control('', Validators.maxLength(50)),
      currentTestID: this.fb.control('', Validators.maxLength(50)),
      currentPublishedName: this.fb.control('', Validators.maxLength(50)),
      currentSecondTestID: this.fb.control('', Validators.maxLength(50)),
      existingRtuNbr: this.fb.control(''),
      additionalChanges: this.fb.control('', Validators.maxLength(1000)),
      haveKit: this.fb.nonNullable.control(false),
      haveSop: this.fb.nonNullable.control(false),
      thirdPartyRights: this.fb.nonNullable.control(false),
      diseaseClinApps: this.fb.control('', Validators.maxLength(500)),
      reagentsList: this.fb.control('', Validators.maxLength(1000)),
      reagentsDesc: this.fb.control('', Validators.maxLength(1000)),
      analytes: this.fb.control('', Validators.maxLength(2500)),
      assay: this.fb.group({
        cghArray: this.fb.nonNullable.control(false),
        cish: this.fb.nonNullable.control(false),
        culture: this.fb.nonNullable.control(false),
        dnaSeq: this.fb.nonNullable.control(false),
        elisa: this.fb.nonNullable.control(false),
        enzymaticAssay: this.fb.nonNullable.control(false),
        fish: this.fb.nonNullable.control(false),
        flowCytometry: this.fb.nonNullable.control(false),
        genotyping: this.fb.nonNullable.control(false),
        hplc: this.fb.nonNullable.control(false),
        immunoassay: this.fb.nonNullable.control(false),
        immunoFl: this.fb.nonNullable.control(false),
        massSpec: this.fb.nonNullable.control(false),
        mlpa: this.fb.nonNullable.control(false),
        multiplexSpec: this.fb.nonNullable.control(false),
        nextGen: this.fb.nonNullable.control(false),
        pcr: this.fb.nonNullable.control(false),
        other: this.fb.nonNullable.control(false),
        description: this.fb.control('', Validators.maxLength(255))
      }),
      platform: this.fb.group({
        luminex: this.fb.nonNullable.control(false),
        nucleicAcids: this.fb.nonNullable.control(false),
        clickIt: this.fb.nonNullable.control(false),
        enzymatic: this.fb.nonNullable.control(false),
        bridged: this.fb.nonNullable.control(false),
        trackerSys: this.fb.nonNullable.control(false),
        prolongGold: this.fb.nonNullable.control(false),
        bioprdictive: this.fb.nonNullable.control(false),
        none: this.fb.nonNullable.control(false)
      }),
      samplePrep: this.fb.control('', Validators.maxLength(500)),
      luminexPlatform: this.fb.nonNullable.control(false),
      techPlatform: this.fb.control('', Validators.maxLength(500)),
      interpretations: this.fb.control('', Validators.maxLength(1000)),
      screeningTest: this.fb.nonNullable.control(false),
      reflexTest: this.fb.nonNullable.control(false),
      partOfPanel: this.fb.nonNullable.control(false),
      notApplicable: this.fb.nonNullable.control(false),
      validationIP: this.fb.nonNullable.control(false),
      prelimFormSubmitted: this.fb.nonNullable.control(false),
      preTrackingNumber: this.fb.control('', Validators.maxLength(100)),
      inventionDisclosure: this.fb.nonNullable.control(false),
      sentOutsideMayo: this.fb.nonNullable.control(false),
      referenceLabDes: this.fb.control('', Validators.maxLength(500)),
      offeredToExClients: this.fb.nonNullable.control(false),
      pcrBasedTest: this.fb.nonNullable.control(false),
      mlpaBasedTest: this.fb.nonNullable.control(false),
      rtuUpdate: this.fb.nonNullable.control(false),
      regulatoryClassification: this.fb.nonNullable.control(false),
      listITReq: this.fb.nonNullable.control(false),
      sharedIDTest: this.fb.nonNullable.control(false),
      reportingName: this.fb.control('', Validators.maxLength(50)),
      testID: this.fb.control('', Validators.maxLength(50)),
      publishedName: this.fb.control('', Validators.maxLength(50)),
      secondTestID: this.fb.control('', Validators.maxLength(50)),
      originalLocation: this.fb.control('', Validators.maxLength(50)),
      testModifications: this.fb.nonNullable.control(false),
      modifications: this.fb.control('', Validators.maxLength(1000)),
      fdaApproved: this.fb.control('U'),
      fdaApprovedKitInsert: this.fb.control('', Validators.maxLength(1000)),
      fdaInstruction: this.fb.nonNullable.control(false),
      instructionModification: this.fb.control('', Validators.maxLength(1000)),
      panelTest: this.fb.nonNullable.control(false),
      panelTestDetails: this.fb.control('', Validators.maxLength(1000)),
      applyRocheRoyalty: this.fb.nonNullable.control(false),
      rocheRoyaltyNotes: this.fb.control('', Validators.maxLength(500)),
      termAndAbbrev: this.fb.control('', Validators.maxLength(1000)),
      specimenType: this.fb.control('', Validators.maxLength(1000)),
      systemPlatform: this.fb.control('', Validators.maxLength(1000)),
      protocols: this.fb.control('', Validators.maxLength(1000)),
      reagentsSupplies: this.fb.control('', Validators.maxLength(1000)),
      instrumentsSoftware: this.fb.control('', Validators.maxLength(1000)),
      rocheRoyaltyChecklist: this.fb.array([])
    });
  }

  private patchForm(data: RtuDetailPageBodyEditDto): void {
    const {rocheRoyaltyChecklist, ...rest} = data;
    this.form.patchValue(rest as Partial<RtuDetailPageBodyEditDto>);

    this.rocheRoyaltyChecklistArray.clear();
    (rocheRoyaltyChecklist ?? []).forEach((item) => {
      this.rocheRoyaltyChecklistArray.push(this.fb.group({
        id: this.fb.control(item.id ?? null),
        rocheRoyaltyDefId: this.fb.control(item.rocheRoyaltyDefId ?? null),
        category: this.fb.control(item.category ?? null),
        label: this.fb.control(item.label ?? null),
        type: this.fb.control(item.type ?? null),
        textValue: this.fb.control(item.textValue ?? '', Validators.maxLength(item.type === 'text' ? 50 : 5))
      }));
    });
  }
}