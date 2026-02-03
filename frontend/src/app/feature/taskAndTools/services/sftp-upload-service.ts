import {inject, Injectable} from '@angular/core';
import {ApiClientService} from '../../../core/http/api-client.service';
import {Observable} from 'rxjs';
import {HttpEvent} from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class SftpUploadService {
  private apiClient = inject(ApiClientService);

  uploadFiles(files: File[]): Observable<HttpEvent<any>> {
    const formData: FormData = new FormData();
    files.forEach(file => {
      formData.append('files', file, file.name);
    });
    return this.apiClient.post<HttpEvent<any>>(
      'api/sftp/upload',
      formData,
      {
        reportProgress: true,
        observe: 'events'
      }
      );
  }

}
