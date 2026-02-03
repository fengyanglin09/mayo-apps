import {Component, inject, ViewChild} from '@angular/core';
import {Message} from 'primeng/message';
import {finalize} from 'rxjs';
import {SftpUploadService} from '../../services/sftp-upload-service';
import {FileUpload} from 'primeng/fileupload';
import {ProgressSpinner} from 'primeng/progressspinner';
import {NgForOf, NgIf} from '@angular/common';
import {Button, ButtonDirective} from 'primeng/button';
import {MessageService, PrimeTemplate} from 'primeng/api';
import {Toast} from 'primeng/toast';
import {Badge} from 'primeng/badge';
import {HttpEventType, HttpResponse} from '@angular/common/http';

@Component({
  selector: 'app-form-dropbox',
  imports: [
    FileUpload,
    ProgressSpinner,
    NgIf,
    ButtonDirective,
    PrimeTemplate,
    Toast,
    Button,
    Badge,
    NgForOf
  ],
  templateUrl: './form-dropbox.html',
  styleUrl: './form-dropbox.css',
  standalone: true
})
export class FormDropbox {

  private sftpUploadService = inject(SftpUploadService);
  private msgService = inject(MessageService);

  @ViewChild('fu') fu!: FileUpload;

  uploading = false;
  progress = 0;

  // tune these
  maxFileSize = 50 * 1024 * 1024; // 50 MB
  accept = '*/*'; // e.g. "application/pdf,image/*"


  /**
   * Called when user clicks Upload (or when we call fu.upload()) in customUpload mode.
   * PrimeNG passes { files: File[], ... } to uploadHandler. :contentReference[oaicite:1]{index=1}
   */
  onUploadHandler(event: any) {
    const files: File[] = event?.files ?? [];
    if (!files.length) return;

    this.uploading = true;
    this.progress = 0;

    this.sftpUploadService.uploadFiles(files).subscribe({
      next: (evt) => {
        if (evt.type === HttpEventType.UploadProgress) {
          const total = evt.total ?? 0;
          if (total > 0) this.progress = Math.round((evt.loaded / total) * 100);
        }

        if (evt instanceof HttpResponse) {
          this.msgService.add({ severity: 'success', summary: 'Uploaded', detail: `${files.length} file(s) uploaded.` });
          this.fu.clear();        // clears UI + internal queue
          this.progress = 100;
          this.uploading = false;
        }
      },
      error: (err) => {
        this.msgService.add({
          severity: 'error',
          summary: 'Upload failed',
          detail: err?.error?.message ?? 'Please try again.'
        });
        this.uploading = false;
      }
    });
  }


  // onUpload(event: any){
  //   this.uploading = true;
  //   const files:File[] = event.files;
  //   const formData = new FormData();
  //
  //
  //   this.sftpUploadService.uploadFile(files)
  //     .pipe(
  //       finalize(() => {this.uploading = false})
  //     )
  //     .subscribe(res => {
  //       // Add upload files to the list
  //       files.forEach((file: File) => {this.uploadedFiles.push(file)});
  //       this.msgs = [];
  //
  //       const message = new Message();
  //       message.severity = 'success';
  //       message.text = `${files.length} file(s) uploaded successfully`
  //       this.msgs.push(
  //         message
  //       )
  //
  //     },
  //       error => {
  //         this.msgs = [];
  //         const message = new Message();
  //         message.severity = 'error';
  //         message.text = `File upload failed: ${error.message}`
  //         this.msgs.push(
  //           message
  //         )
  //       }
  //     )
  //
  // };



}
