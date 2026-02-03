import {Component, inject, ViewChild} from '@angular/core';
import {SftpUploadService} from '../../services/sftp-upload-service';
import {FileUpload} from 'primeng/fileupload';
import {MessageService, PrimeTemplate} from 'primeng/api';
import {Toast} from 'primeng/toast';
import {HttpEventType, HttpResponse} from '@angular/common/http';
import {formatBytes, isAcceptedFileType} from '../../../../shared';
import {ButtonDirective} from 'primeng/button';

@Component({
  selector: 'app-form-dropbox',
  imports: [
    FileUpload,
    Toast,
    ButtonDirective,
    PrimeTemplate
  ],
  templateUrl: './form-dropbox.html',
  styleUrl: './form-dropbox.css',
  standalone: true
})
export class FormDropbox {

  protected readonly formatBytes = formatBytes;

  protected fileLimit: number = 5; // maximum number of files allowed

  private uploadSvc = inject(SftpUploadService);
  private msg = inject(MessageService);

  @ViewChild('fu') fu!: FileUpload;

  files: File[] = [];

  dragging = false;
  uploading = false;
  progress = 0;

  // tune these
  maxFileSize = 50 * 1024 * 1024; // 50 MB
  accept = '.xml'; // e.g. "application/pdf,image/*"


// Called by PrimeNG (Choose Files) AND our drop zone
  addFiles(newFiles: File[]) {
    const existing = new Set(this.files.map(f => this.keyOf(f)));

    for (const f of newFiles) {
      if (f.size > this.maxFileSize) {
        this.msg.add({ severity: 'warn', summary: 'File too large', detail: f.name });
        continue;
      }
      if (this.accept !== '*/*' && !isAcceptedFileType(f, this.accept)) {
        this.msg.add({ severity: 'warn', summary: 'File type not allowed', detail: f.name });
        continue;
      }

      const k = this.keyOf(f);
      if (!existing.has(k)) {
        this.files.push(f);
        existing.add(k);
      }
    }

    if(this.files.length > this.fileLimit) {
      this.msg.add({ severity: 'warn', summary: 'Too many files', detail: `Maximum ${this.fileLimit} files allowed.` });
    }

  }

  // PrimeNG "Choose" callback
  onPrimeSelect(event: any) {
    this.addFiles(event?.files ?? []);
  }

  // Drop zone handlers
  onDragOver(ev: DragEvent) {
    ev.preventDefault();
    ev.stopPropagation();
    this.dragging = true;
  }

  onDragLeave(ev: DragEvent) {
    ev.preventDefault();
    ev.stopPropagation();
    this.dragging = false;
  }

  onDrop(ev: DragEvent) {
    ev.preventDefault();
    ev.stopPropagation();
    this.dragging = false;

    const dt = ev.dataTransfer;
    if (!dt?.files?.length) return;

    this.addFiles(Array.from(dt.files));
  }

  remove(i: number) {
    this.files.splice(i, 1);
  }

  clear() {
    this.files = [];
    this.progress = 0;
  }

  uploadAll() {
    if (!this.files.length || this.uploading) return;

    this.uploading = true;
    this.progress = 0;

    this.uploadSvc.uploadFiles(this.files).subscribe({
      next: (evt) => {
        if (evt.type === HttpEventType.UploadProgress) {
          const total = evt.total ?? 0;
          if (total > 0) this.progress = Math.round((evt.loaded / total) * 100);
        }

        if (evt instanceof HttpResponse) {
          this.msg.add({
            severity: 'success',
            summary: 'Uploaded',
            detail: `${this.files.length} file(s) uploaded.`
          });
          this.clear();
          this.progress = 100;
          this.uploading = false;
        }
      },
      error: (err) => {
        this.msg.add({
          severity: 'error',
          summary: 'Upload failed',
          detail: err?.error?.message ?? 'Please try again.'
        });
        this.uploading = false;
      }
    });
  }

  private keyOf(f: File): string {
    return `${f.name}|${f.size}|${f.lastModified}`;
  }


}
