import { ChangeDetectorRef, Component, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject } from 'rxjs';
import { finalize, takeUntil } from 'rxjs/operators';
import { CardModule } from 'primeng/card';
import { DividerModule } from 'primeng/divider';
import { TableModule } from 'primeng/table';
import {
  AssayOrigDto,
  PlatformsOrigDto,
  QuestionDto,
  RequestOrigDto,
  RequestOrigFormDto,
  RocheRoyaltyChecklistDto
} from '../../services/detailed-form-page-models/request-orig-form-dto.model';
import { DetailedFormPageService } from '../../services/detailed-form-page.service';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';


@UntilDestroy()
@Component({
  selector: 'app-original-form',
  imports: [CommonModule, FormsModule, CardModule, DividerModule, TableModule],
  templateUrl: './original-form.html',
  styleUrl: './original-form.css',
  standalone: true
})
export class OriginalForm implements OnInit, OnDestroy {
  originalForm: RequestOrigFormDto | null = null;
  selectedFormType: 'rtu' | 'original' = 'original';
  assayTypes: string[] = [];
  platformReagents: string[] = [];
  plannedUse: string[] = [];
  questions: QuestionDto[] = [];
  rocheRoyaltyChecklist: RocheRoyaltyChecklistDto[] = [];
  kitUrls: string[] = [];
  sopUrls: string[] = [];
  loading = true;
  private readonly destroy$ = new Subject<void>();
  private isDestroyed = false;

  constructor(
    private route: ActivatedRoute,
    private detailedFormPageService: DetailedFormPageService,
    private changeDetectorRef: ChangeDetectorRef
  ) {
  }

  ngOnInit(): void {
    this.route.parent?.paramMap.pipe(
      takeUntil(this.destroy$)
    ).subscribe((params) => {
      const trackId = params.get('trackId');
      if (!trackId) {
        this.resetView();
        this.loading = false;
        this.detectChangesIfAlive();
        return;
      }

      this.loading = true;
      this.resetView();

      this.detailedFormPageService.getOriginalFormByTrackingNumber(trackId)
        .pipe(
          untilDestroyed(this),
          finalize(() => {
            this.loading = false;
            this.detectChangesIfAlive();
          })
        )
        .subscribe({
        next: (data) => {
          const normalizedData = this.normalizeOriginalForm(data);

          this.originalForm = normalizedData;
          this.selectedFormType = normalizedData.selectedFormType;
          this.assayTypes = this.buildAssayTypes(normalizedData.assayOrig);
          this.platformReagents = this.buildPlatformReagents(normalizedData.platformsOrig);
          this.plannedUse = this.buildPlannedUse(normalizedData.requestOrig);
          this.questions = this.buildQuestions(normalizedData);
          this.rocheRoyaltyChecklist = normalizedData.rrChklistVw ?? [];
          this.kitUrls = this.splitDelimitedValues(normalizedData.formOrig.kitURL);
          this.sopUrls = this.splitDelimitedValues(normalizedData.formOrig.sopURL);
          this.detectChangesIfAlive();
        },
        error: () => {
          this.resetView();
          this.detectChangesIfAlive();
        }
      });
    });
  }

  ngOnDestroy(): void {
    this.isDestroyed = true;
    this.destroy$.next();
    this.destroy$.complete();
    this.resetView();
    this.loading = false;
  }

  private detectChangesIfAlive(): void {
    if (!this.isDestroyed) {
      this.changeDetectorRef.detectChanges();
    }
  }

  private normalizeOriginalForm(data: RequestOrigFormDto): RequestOrigFormDto {
    return {
      selectedFormType: data.selectedFormType ?? 'original',
      formOrig: data.formOrig ?? this.createEmptyFormOrig(),
      requestOrig: data.requestOrig ?? this.createEmptyRequestOrig(),
      assayOrig: data.assayOrig ?? this.createEmptyAssayOrig(),
      platformsOrig: data.platformsOrig ?? this.createEmptyPlatformsOrig(),
      consultant: data.consultant ?? this.createEmptyPerson(),
      consultant2: data.consultant2 ?? null,
      submitter: data.submitter ?? this.createEmptyPerson(),
      additionalContact: data.additionalContact ?? this.createEmptyPerson(),
      liaisonSub: data.liaisonSub ?? this.createEmptyPerson(),
      rrChklistVw: data.rrChklistVw ?? []
    };
  }

  private resetView(): void {
    this.originalForm = null;
    this.selectedFormType = 'original';
    this.assayTypes = [];
    this.platformReagents = [];
    this.plannedUse = [];
    this.questions = [];
    this.rocheRoyaltyChecklist = [];
    this.kitUrls = [];
    this.sopUrls = [];
  }

  private createEmptyPerson() {
    return {
      name: '',
      email: '',
      phone: '',
      laboratory: '',
      division: '',
      site: '',
      otherSite: ''
    };
  }

  private createEmptyFormOrig() {
    return {
      trackingNumber: '',
      submittedDt: '',
      propSubDt: '',
      testName: '',
      productUse: '',
      productUseDesc: '',
      kitURL: '',
      kitLinked: false,
      kitAttached: false,
      kitMailed: false,
      haveSOP: false,
      sopURL: '',
      sopLinked: false,
      sopAttached: false,
      sopMailed: false,
      analytes: '',
      thirdPartyRights: false,
      methodAssay: '',
      diseaseCondition: '',
      haveKit: false,
      type: '',
      attachments: '',
      version: ''
    };
  }

  private createEmptyRequestOrig() {
    return {
      interpretations: '',
      pcrBasedTest: false,
      luminexPlatform: false,
      samplePrep: '',
      diseaseClinApps: '',
      profTestingPlan: '',
      techPlatform: '',
      offeredToExClients: false,
      sentOutsideMayo: false,
      propGoliveDt: '',
      modstoExistingTest: false,
      modDesc: '',
      testCode: '',
      screeningTest: false,
      reflexTest: false,
      partOfPanel: false,
      notApplicable: false,
      validationIP: false,
      prelimFormSubmitted: false,
      mlpaBasedTest: false,
      rtuUpdate: false,
      regulatoryClassification: false,
      prioritized: false,
      prioritizationDesc: '',
      listITReq: false,
      sharedIDTest: false,
      reportingName: '',
      testID: '',
      publishedName: '',
      secondTestID: '',
      originalLocation: '',
      otherLocation: '',
      testModifications: false,
      modifications: '',
      referenceLab: false,
      referenceLabDes: '',
      dlmp: false,
      annualVolume: '',
      nppaaml: false,
      fdaApproved: null,
      fdaInstruction: false,
      instructionModification: '',
      panelTest: false,
      panelTestDetails: '',
      currentReportingName: '',
      currentTestID: '',
      currentPublishedName: '',
      currentSecondTestID: '',
      additionalChanges: '',
      labDevTest: false,
      preTrackingNumber: '',
      inventionDisclosure: false,
      reagentsAvailability: null,
      reagentInAlreadyImplementedTest: null,
      reagentsList: '',
      reagentsDesc: '',
      existingRtuNbr: ''
    };
  }

  private createEmptyAssayOrig() {
    return {
      cghArray: false,
      cish: false,
      dnaSeq: false,
      elisa: false,
      enzymaticAssay: false,
      fish: false,
      flowCytometry: false,
      genotyping: false,
      hplc: false,
      immunoassay: false,
      immunoFl: false,
      massSpec: false,
      multiplexSpec: false,
      pcr: false,
      other: false,
      description: '',
      culture: false,
      mlpa: false,
      nextGen: false
    };
  }

  private createEmptyPlatformsOrig() {
    return {
      luminex: false,
      nucleicAcids: false,
      clickIt: false,
      enzymatic: false,
      bridged: false,
      trackerSys: false,
      prolongGold: false,
      bioprdictive: false,
      none: false
    };
  }

  private splitDelimitedValues(value?: string): string[] {
    return value
      ?.split(';')
      .map((item) => item.trim())
      .filter(Boolean) ?? [];
  }

  private buildAssayTypes(assayOrig: AssayOrigDto): string[] {
    const items: string[] = [];

    if (assayOrig.cghArray) items.push('CGH Array');
    if (assayOrig.cish) items.push('CISH');
    if (assayOrig.culture) items.push('Culture');
    if (assayOrig.dnaSeq) items.push('DNA Sequencing');
    if (assayOrig.elisa) items.push('ELISA');
    if (assayOrig.enzymaticAssay) items.push('Enzymatic Assay');
    if (assayOrig.fish) items.push('FISH');
    if (assayOrig.flowCytometry) items.push('Flow Cytometry');
    if (assayOrig.genotyping) items.push('Genotyping');
    if (assayOrig.hplc) items.push('HPLC');
    if (assayOrig.immunoassay) items.push('Immunoassay');
    if (assayOrig.immunoFl) items.push('Immunofluorescence');
    if (assayOrig.massSpec) items.push('Mass Spectrometry');
    if (assayOrig.mlpa) items.push('MLPA');
    if (assayOrig.multiplexSpec) items.push('Multiplex Assay');
    if (assayOrig.nextGen) items.push('Next Generation');
    if (assayOrig.other) items.push(`Other${assayOrig.description ? `: ${assayOrig.description}` : ''}`);
    if (assayOrig.pcr) items.push('PCR');

    return items;
  }

  private buildPlatformReagents(platformsOrig: PlatformsOrigDto): string[] {
    const items: string[] = [];

    if (platformsOrig.luminex) items.push('Luminex platform');
    if (platformsOrig.nucleicAcids) items.push('Locked Nucleic Acids');
    if (platformsOrig.clickIt) items.push('Click It chemistry');
    if (platformsOrig.enzymatic) items.push('Enzymatic or RNA Fusion probes');
    if (platformsOrig.bridged) items.push('Bridged nucleic acids');
    if (platformsOrig.trackerSys) items.push('Cell Tracker or I tracker systems');
    if (platformsOrig.prolongGold) items.push('Prolong Gold reagent');
    if (platformsOrig.bioprdictive) items.push('Biopredictive software');
    if (platformsOrig.none) items.push('None Apply');

    return items;
  }

  private buildPlannedUse(requestOrig: RequestOrigDto): string[] {
    const items: string[] = [];

    if (requestOrig.screeningTest) items.push('As a Survey');
    if (requestOrig.reflexTest) items.push('Reflex');
    if (requestOrig.partOfPanel) items.push('Part of Panel');

    return items;
  }

  private buildQuestions(data: RequestOrigFormDto): QuestionDto[] {
    const { formOrig, requestOrig } = data;
    const questions: QuestionDto[] = [];

    if (formOrig.thirdPartyRights) {
      questions.push({
        question: 'Are you aware of any potential third-party rights?',
        answer: 'Yes'
      });
    }

    if (requestOrig.validationIP && !formOrig.version) {
      questions.push({
        question: 'Does this test contain IP or patentable material that needs to be reviewed by patent liaison group before NYS submission?',
        answer: 'Yes'
      });
    }

    if (requestOrig.prelimFormSubmitted && !formOrig.version) {
      questions.push({ question: 'Was a preliminary search form submitted?', answer: 'Yes' });
      questions.push({ question: 'PRE Tracking Number', answer: requestOrig.preTrackingNumber ?? '' });
    }

    if (requestOrig.inventionDisclosure) {
      questions.push({
        question: 'Has an invention disclosure form been submitted to Business Development related to this test?',
        answer: 'Yes'
      });
    }

    if (requestOrig.sentOutsideMayo) {
      questions.push({ question: 'Is test currently referred to another reference lab?', answer: 'Yes' });
      questions.push({ question: 'Referral Lab', answer: requestOrig.referenceLabDes ?? '' });
    }

    if (requestOrig.offeredToExClients && !!formOrig.version) {
      questions.push({ question: 'Will this test be offered to external clients?', answer: 'Yes' });
    }

    if (requestOrig.pcrBasedTest) {
      questions.push({ question: 'Is this a PCR-based test?', answer: 'Yes' });
    }

    if (requestOrig.mlpaBasedTest && !!formOrig.version) {
      questions.push({ question: 'Is this an MLPA-based test?', answer: 'Yes' });
    }

    if (requestOrig.rtuUpdate) {
      questions.push({ question: 'Is this an RTU Update only?', answer: 'Yes' });
    }

    if (requestOrig.regulatoryClassification) {
      questions.push({ question: 'Is this a regulatory classification only?', answer: 'Yes' });
    }

    if (requestOrig.listITReq && !formOrig.version) {
      questions.push({ question: 'Is this request for an RTU # to fulfill the LISTIT requirement only?', answer: 'Yes' });
    }

    if (requestOrig.sharedIDTest) {
      questions.push({ question: 'Is this a shared ID test (ex. Equivalent, cloned test)?', answer: 'Yes' });
      questions.push({ question: 'Reporting Name', answer: requestOrig.reportingName ?? '' });
      questions.push({ question: 'Test ID', answer: requestOrig.testID ?? '' });
      questions.push({ question: 'Published Name', answer: requestOrig.publishedName ?? '' });
      questions.push({ question: 'Second Test ID', answer: requestOrig.secondTestID ?? '' });
      questions.push({ question: 'Original Location', answer: requestOrig.originalLocation ?? '' });
    }

    if (requestOrig.testModifications) {
      questions.push({
        question: 'Are there any modifications to the existing shared I.D. test?',
        answer: 'Yes'
      });
      questions.push({ question: 'What are the modifications to the test', answer: requestOrig.modifications ?? '' });
    }

    if (requestOrig.fdaApproved === 'Y') {
      questions.push({ question: 'Is this an FDA approved test?', answer: 'Yes' });

      if (!requestOrig.fdaInstruction) {
        questions.push({ question: 'Is the test used per Manufacturer’s instructions', answer: 'No' });
        questions.push({
          question: 'What is the modification to the test or how is it used off label?',
          answer: requestOrig.instructionModification ?? ''
        });
      }
    }

    if (requestOrig.panelTest) {
      questions.push({
        question: 'Is this gene included or intended to be included in a panel?',
        answer: 'Yes'
      });
      questions.push({
        question: 'Additional panel test details and text box response',
        answer: requestOrig.panelTestDetails ?? ''
      });
    }

    return questions;
  }

}
