import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {ActivatedRoute} from '@angular/router';
import {Router} from '@angular/router';
import {CardModule} from 'primeng/card';
import {DividerModule} from 'primeng/divider';
import {TableModule} from 'primeng/table';
import {Button} from 'primeng/button';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {DetailedFormPageService} from '../../services/detailed-form-page.service';
import {
  BODY_QUESTION_CONFIG,
  DESIGN_PLAN_CONFIG,
  PLANNED_USE_LABELS,
  ASSAY_LABELS,
  PLATFORM_LABELS,
  DesignPlanPromptConfig,
  QuestionRowConfig,
  isEmptyFormVersion,
  isV1FormVersion
} from './form-detail-body-section.config';
import {RtuDetailPageBodySectionDto} from '../../services/detailed-form-page-models/rtu-detail-page-body-section.dto';

interface QuestionRow {
  question: string;
  answer: string;
}

interface DesignPlanRow {
  question: string;
  answer: string;
}

@UntilDestroy()
@Component({
  selector: 'app-form-detail-body-section',
  imports: [CommonModule, CardModule, DividerModule, TableModule, Button],
  templateUrl: './form-detail-body-section.html',
  styleUrl: './form-detail-body-section.css',
  standalone: true
})
export class FormDetailBodySection implements OnInit {
  bodySectionData: RtuDetailPageBodySectionDto | null = null;
  assayTypes: string[] = [];
  platformReagents: string[] = [];
  plannedUse: string[] = [];
  questions: QuestionRow[] = [];
  designPlans: DesignPlanRow[] = [];
  attachmentLinks: string[] = [];
  loading = true;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private detailedFormPageService: DetailedFormPageService,
    private changeDetectorRef: ChangeDetectorRef
  ) {
  }

  ngOnInit(): void {
    this.route.parent?.paramMap.pipe(
      untilDestroyed(this)
    ).subscribe((params) => {
      const trackId = params.get('trackId');
      if (!trackId) {
        this.resetView();
        this.loading = false;
        this.changeDetectorRef.detectChanges();
        return;
      }

      this.loading = true;
      this.resetView();

      this.detailedFormPageService.getDetailedFormBodySectionInfo(trackId).pipe(
        untilDestroyed(this)
      ).subscribe({
        next: (data) => {
          this.bodySectionData = data;
          this.assayTypes = this.buildAssayTypes(data);
          this.platformReagents = this.buildPlatformReagents(data);
          this.plannedUse = this.buildPlannedUse(data);
          this.questions = this.buildQuestionRows(data, BODY_QUESTION_CONFIG);
          this.designPlans = this.buildDesignPlans(data);
          this.attachmentLinks = this.buildAttachmentLinks(data);
          this.loading = false;
          this.changeDetectorRef.detectChanges();
        },
        error: () => {
          this.resetView();
          this.loading = false;
          this.changeDetectorRef.detectChanges();
        }
      });
    });
  }

  isLink(value: string): boolean {
    return /^(https?:\/\/|www\.|file:)/i.test(value);
  }

  toHref(value: string): string {
    if (/^www\./i.test(value)) {
      return `http://${value}`;
    }

    return value;
  }

  navigateToEdit(): void {
    this.router.navigate(['../body-section/edit'], {relativeTo: this.route});
  }

  isV1Version(version?: string | null): boolean {
    return isV1FormVersion(version);
  }

  isEmptyVersion(version?: string | null): boolean {
    return isEmptyFormVersion(version);
  }

  private resetView(): void {
    this.bodySectionData = null;
    this.assayTypes = [];
    this.platformReagents = [];
    this.plannedUse = [];
    this.questions = [];
    this.designPlans = [];
    this.attachmentLinks = [];
  }

  private splitDelimitedValues(value?: string): string[] {
    return value
      ?.split(/[;\r\n]+/)
      .map((item) => item.trim())
      .filter(Boolean) ?? [];
  }

  private buildAssayTypes(data: RtuDetailPageBodySectionDto): string[] {
    if (!data.assay) {
      return [];
    }

    const items = ASSAY_LABELS
      .filter(({key}) => !!data.assay?.[key])
      .map(({label}) => label);

    if (data.assay.other) {
      items.push(`Other${data.assay.description ? `: ${data.assay.description}` : ''}`);
    }

    return [...new Set(items)];
  }

  private buildPlatformReagents(data: RtuDetailPageBodySectionDto): string[] {
    if (!data.platform) {
      return [];
    }

    return PLATFORM_LABELS
      .filter(({key}) => !!data.platform?.[key])
      .map(({label}) => label);
  }

  private buildPlannedUse(data: RtuDetailPageBodySectionDto): string[] {
    return PLANNED_USE_LABELS
      .filter((item) => item.include(data))
      .map((item) => item.label);
  }

  private buildQuestionRows(data: RtuDetailPageBodySectionDto, config: QuestionRowConfig[]): QuestionRow[] {
    return config
      .filter((item) => item.include ? item.include(data) : true)
      .map((item) => ({
        question: this.resolveQuestionLabel(data, item),
        answer: item.value(data)
      }));
  }

  private buildDesignPlans(data: RtuDetailPageBodySectionDto): DesignPlanRow[] {
    return DESIGN_PLAN_CONFIG.map((item, index) => ({
      question: `${index + 1}. ${this.resolvePromptLabel(data, item)}`,
      answer: this.resolveDesignPlanAnswer(data, item.code)
    }));
  }

  private buildAttachmentLinks(data: RtuDetailPageBodySectionDto): string[] {
    const linkValues = data.links.map((item) => item.link).filter((item): item is string => !!item);
    const attachmentValues = this.splitDelimitedValues(data.form.attachments);

    return [...new Set([...linkValues, ...attachmentValues])];
  }

  private resolveQuestionLabel(data: RtuDetailPageBodySectionDto, config: QuestionRowConfig): string {
    if (typeof config.fallbackLabel === 'function') {
      return config.fallbackLabel(data);
    }

    if (!config.code) {
      return config.fallbackLabel;
    }

    return data.rtuQuestions.find((item) => item.code === config.code)?.question ?? config.fallbackLabel;
  }

  private resolvePromptLabel(data: RtuDetailPageBodySectionDto, config: DesignPlanPromptConfig): string {
    if (!config.code) {
      return config.fallbackLabel;
    }

    return data.rtuQuestions.find((item) => item.code === config.code)?.question ?? config.fallbackLabel;
  }

  private resolveDesignPlanAnswer(data: RtuDetailPageBodySectionDto, code?: string): string {
    switch (code) {
      case 'TERM_AND_ABBREV':
        return data.request.termAndAbbrev ?? '';
      case 'SPECIMEN_TYPE':
        return data.request.specimenType ?? '';
      case 'SYSTEM_PLATFORM':
        return data.request.systemPlatform ?? '';
      case 'PROTOCOLS':
        return data.request.protocols ?? '';
      case 'REAGENTS_SUPPLIES':
        return data.request.reagentsSupplies ?? '';
      case 'INSTRUMENTS_SOFTWARE':
        return data.request.instrumentsSoftware ?? '';
      default:
        return '';
    }
  }

}
