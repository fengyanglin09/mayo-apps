import {inject, Injectable} from '@angular/core';
import {ApiClientService} from '../../../core/http/api-client.service';
import {FormViewRow} from './form-view-service.model';
import {PageResponse} from '../../../shared/models/page-response.model';
import {shareReplay} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class FormViewService {

  private apiClient = inject(ApiClientService);

  getFormView(phase: string, type: string, page: number){
    return this.apiClient.post<PageResponse<FormViewRow>>(`api/form-view`, page)
      .pipe(shareReplay())
      ;
  }

}
