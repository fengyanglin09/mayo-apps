import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { QuillModule } from 'ngx-quill';
import { ButtonModule } from 'primeng/button';
import { SelectModule } from 'primeng/select';
import { FormsModule } from '@angular/forms';
import { CardModule } from 'primeng/card';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { Observable, of } from 'rxjs';
import { catchError, distinctUntilChanged, filter, finalize, map, shareReplay, switchMap, take, tap } from 'rxjs/operators';
import { GeneratedResponseLetter } from '../../../taskAndTools/services/generated-response-letter.model';
import { FormDetailResponseLetterService } from '../../../taskAndTools/services/form-detail-response-letter.service';
import { ResponseLetterService } from '../../../taskAndTools/services/response-letter.service';
import { ResponseLetterRow } from '../../../taskAndTools/services/response-letter.model';
import { DetailedFormPageService } from '../../services/detailed-form-page.service';

@Component({
  selector: 'app-form-detail-response-letter',
  templateUrl: './form-detail-response-letter.html',
  styleUrls: ['./form-detail-response-letter.css'],
  standalone: true,
  imports: [ReactiveFormsModule, QuillModule, ButtonModule, SelectModule, FormsModule, CardModule, CommonModule, TableModule]
})
export class FormDetailResponseLetter implements OnInit {
  responseLetters$: Observable<GeneratedResponseLetter[]> = of([]);
  letterTypes$: Observable<ResponseLetterRow[]> = of([]);
  letterTypes: ResponseLetterRow[] = [];
  letterTypeMap: Map<number, string> = new Map();
  selectedLetter: GeneratedResponseLetter | null = null;
  currentMode: 'list' | 'add' | 'edit' = 'list';
  currentFormId: number | null = null;
  trackId: string | null = null;
  loading = false;
  saving = false;
  form: FormGroup;

  constructor(
    private cdr: ChangeDetectorRef,
    private route: ActivatedRoute,
    private detailedFormPageService: DetailedFormPageService,
    private formDetailResponseLetterService: FormDetailResponseLetterService,
    private responseLetterService: ResponseLetterService,
    private fb: FormBuilder
  ) {

    this.letterTypes$ = this.responseLetterService.getAll().pipe(
      map((letters): ResponseLetterRow[] => letters || []),
      tap((letters) => {
        this.letterTypes = letters;
        this.letterTypeMap = new Map(
          letters
            .filter((letter) => letter.id != null)
            .map((letter) => [letter.id as number, letter.name || 'Unnamed'])
        );
      }),
      catchError((error) => {
        console.error('Error fetching letter types:', error);
        this.letterTypes = [];
        return of([]);
      }),
      shareReplay(1)
    );

    this.form = this.fb.group({
      responseLetter: [null, Validators.required],
      letterText: ['', Validators.required],
    });
  }

  ngOnInit(): void {
    this.currentMode = 'list';

    this.letterTypes$.pipe(take(1)).subscribe();

    this.route.parent?.paramMap.pipe(
      map((params) => params.get('trackId')),
      filter((trackId): trackId is string => !!trackId),
      distinctUntilChanged()
    ).subscribe((trackId) => {
      this.trackId = trackId;
      this.loadResponseLettersByTrackingNumber(trackId);
    });
  }

  switchToAddMode(): void {
    this.currentMode = 'add';
    this.selectedLetter = this.createEmptyLetter();
    this.form.reset({ responseLetter: null, letterText: '' });
  }

  switchToEditMode(letter: GeneratedResponseLetter): void {
    this.currentMode = 'edit';
    this.selectedLetter = { ...letter };
    this.form.patchValue({
      responseLetter: this.letterTypes.find((item) => item.id === letter.responseLetterId) ?? null,
      letterText: this.decodeHtmlEntities(letter.letterText ?? ''),
    });
  }

  onResponseLetterChange(selectedResponseLetter: ResponseLetterRow | null): void {
    this.form.patchValue({
      letterText: this.decodeHtmlEntities(selectedResponseLetter?.templateTxt ?? '')
    });
  }

  save(): void {
    if (this.saving) {
      return;
    }

    if (!this.form.valid || this.currentFormId == null) {
      this.form.markAllAsTouched();
      return;
    }

    const formValue = this.form.getRawValue();
    const selectedResponseLetter = formValue.responseLetter as ResponseLetterRow | null;

    if (selectedResponseLetter?.id == null) {
      return;
    }

    const baseLetter = this.selectedLetter || this.createEmptyLetter();
    const payload: GeneratedResponseLetter = {
      id: this.currentMode === 'edit' ? baseLetter.id : null,
      formId: this.currentFormId,
      responseLetterId: selectedResponseLetter.id,
      letterText: this.encodeHtmlEntities(formValue.letterText ?? ''),
      updtUser: baseLetter.updtUser,
      updtTime: baseLetter.updtTime,
    };

    const request$ = this.currentMode === 'edit' && payload.id != null
      ? this.formDetailResponseLetterService.updateGeneratedResponseLetter(payload.id, payload)
      : this.formDetailResponseLetterService.addGeneratedResponseLetter(payload);

    this.saving = true;

    request$.pipe(
      take(1),
      finalize(() => {
        this.saving = false;
        this.cdr.detectChanges();
      })
    ).subscribe({
      next: () => {
        this.saving = false;
        this.currentMode = 'list';
        this.selectedLetter = null;
        this.form.reset({ responseLetter: null, letterText: '' });
        this.cdr.detectChanges();
        this.refreshResponseLetters();
      },
      error: (error) => {
        this.saving = false;
        this.cdr.detectChanges();
        console.error('Error saving generated response letter:', error);
      }
    });
  }

  cancel(): void {
    this.currentMode = 'list';
    this.selectedLetter = null;
  }

  delete(letter: GeneratedResponseLetter): void {
    if (letter?.id) {
      this.formDetailResponseLetterService.deleteGeneratedResponseLetter(letter.id)
        .pipe(
          take(1),
          finalize(() => {
            this.loading = false;
          })
        )
        .subscribe({
          next: () => {
            this.loading = true;
            this.refreshResponseLetters();
          },
          error: (error) => console.error('Error deleting generated response letter:', error)
        });
    } else {
      console.warn('Delete operation failed: Invalid letter or missing ID');
    }
  }

  async generatePdf(letter: GeneratedResponseLetter): Promise<void> {
    const letterContent = this.decodeHtmlEntities(letter.letterText?.trim() || '<p>No letter content available.</p>');
    const fileName = `response-letter-${this.getPdfTimestamp()}.pdf`;

    try {
      const html2pdf = (await import('html2pdf.js')).default;
      const pdfSource = await this.createPdfSource(letterContent);

      if (!pdfSource) {
        console.error('Unable to generate PDF content.');
        return;
      }

      try {
        await html2pdf().set(this.buildPdfOptions(pdfSource.pdfContent, fileName)).from(pdfSource.pdfContent).save();
      } finally {
        this.destroyPdfSource(pdfSource.pdfContainer);
      }
    } catch (error) {
      console.error('Error generating PDF:', error);
    }
  }

  getLetterTypeName(responseLetterId: number | null): string {
    if (responseLetterId == null) {
      return 'Unknown';
    }

    return this.letterTypeMap.get(responseLetterId) || 'Unknown';
  }

  private loadResponseLettersByTrackingNumber(trackId: string): void {
    this.loading = true;

    this.responseLetters$ = this.detailedFormPageService.getDetailedFormHeaderSectionInfo(trackId).pipe(
      switchMap((headerSection) => {
        this.currentFormId = headerSection.formId;

        if (headerSection.formId == null) {
          return of([]);
        }

        return this.formDetailResponseLetterService.getGeneratedResponseLettersByFormId(headerSection.formId);
      }),
      map((letters): GeneratedResponseLetter[] => letters ?? []),
      catchError((error) => {
        this.currentFormId = null;
        console.error('Error fetching generated response letters:', error);
        return of([]);
      }),
      finalize(() => {
        this.loading = false;
      })
    );
  }

  private refreshResponseLetters(): void {
    if (this.currentFormId == null) {
      this.responseLetters$ = of([]);
      this.loading = false;
      return;
    }

    this.loading = true;

    this.responseLetters$ = this.formDetailResponseLetterService.getGeneratedResponseLettersByFormId(this.currentFormId).pipe(
      map((letters): GeneratedResponseLetter[] => letters ?? []),
      catchError((error) => {
        console.error('Error refreshing generated response letters:', error);
        return of([]);
      }),
      finalize(() => {
        this.loading = false;
      })
    );
  }

  private createEmptyLetter(): GeneratedResponseLetter {
    return {
      id: null,
      formId: this.currentFormId,
      responseLetterId: null,
      letterText: '',
      updtUser: null,
      updtTime: null,
    };
  }

  private escapeHtml(value: string): string {
    return value
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#39;');
  }

  private decodeHtmlEntities(value: string): string {
    if (!value) {
      return '';
    }

    const textarea = document.createElement('textarea');
    textarea.innerHTML = value;
    return textarea.value;
  }

  private encodeHtmlEntities(value: string): string {
    if (!value) {
      return '';
    }

    const textarea = document.createElement('textarea');
    textarea.textContent = value;
    return textarea.innerHTML;
  }

  private createPdfContainer(letterContent: string): HTMLDivElement {
    const container = document.createElement('div');

    container.style.position = 'fixed';
    container.style.left = '0';
    container.style.top = '0';
    container.style.width = '100vw';
    container.style.height = '100vh';
    container.style.display = 'flex';
    container.style.justifyContent = 'center';
    container.style.alignItems = 'flex-start';
    container.style.padding = '24px';
    container.style.background = '#ffffff';
    container.style.opacity = '0.01';
    container.style.pointerEvents = 'none';
    container.style.zIndex = '9999';
    container.style.overflow = 'auto';

    container.innerHTML = `
      <div class="pdf-document" style="width: 794px; background: #ffffff; color: #111827; font-family: Arial, Helvetica, sans-serif; box-sizing: border-box; display: block;">
        <div style="padding: 32px; line-height: 1.5; font-size: 14px; box-sizing: border-box;">
          <div class="letter-content">${letterContent}</div>
        </div>
      </div>
    `;

    return container;
  }

  private async createPdfSource(letterContent: string): Promise<{ pdfContainer: HTMLDivElement; pdfContent: HTMLElement } | null> {
    const pdfContainer = this.createPdfContainer(letterContent);
    const pdfContent = pdfContainer.querySelector('.pdf-document') as HTMLElement | null;

    if (!pdfContent) {
      return null;
    }

    document.body.appendChild(pdfContainer);
    await this.waitForPdfRender();

    return { pdfContainer, pdfContent };
  }

  private destroyPdfSource(pdfContainer: HTMLDivElement): void {
    if (document.body.contains(pdfContainer)) {
      document.body.removeChild(pdfContainer);
    }
  }

  private buildPdfOptions(pdfContent: HTMLElement, fileName: string): Record<string, unknown> {
    return {
      margin: [12, 12, 12, 12],
      filename: fileName,
      image: { type: 'jpeg', quality: 0.98 },
      html2canvas: {
        scale: 2,
        useCORS: true,
        backgroundColor: '#ffffff',
        windowWidth: pdfContent.scrollWidth,
        windowHeight: pdfContent.scrollHeight,
        scrollX: 0,
        scrollY: 0
      },
      jsPDF: {
        unit: 'mm',
        format: 'a4',
        orientation: 'portrait'
      },
      pagebreak: {
        mode: ['css', 'legacy']
      }
    };
  }

  private getPdfTimestamp(): string {
    const now = new Date();
    const year = now.getFullYear();
    const month = String(now.getMonth() + 1).padStart(2, '0');
    const day = String(now.getDate()).padStart(2, '0');
    const hours = String(now.getHours()).padStart(2, '0');
    const minutes = String(now.getMinutes()).padStart(2, '0');

    return `${year}-${month}-${day}-${hours}-${minutes}`;
  }

  private waitForPdfRender(): Promise<void> {
    return new Promise((resolve) => {
      requestAnimationFrame(() => {
        requestAnimationFrame(() => resolve());
      });
    });
  }
}
