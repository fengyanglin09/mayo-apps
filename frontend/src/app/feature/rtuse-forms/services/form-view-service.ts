import {inject, Injectable} from '@angular/core';
import {ApiClientService} from '../../../core/http/api-client.service';
import {FormViewRow} from './form-view-service.model';
import {PageResponse} from '../../../shared/models/pageResponse.model';
import {Observable, shareReplay} from 'rxjs';
import {PageRequest} from '../../../shared/models/pageRequest.model';

@Injectable({
  providedIn: 'root',
})
export class FormViewService {

  private apiClient = inject(ApiClientService);

  getPaginatedFormViews(request: PageRequest): Observable<PageResponse<FormViewRow>> {
    return this.apiClient.post<PageResponse<any>>('/api/form-views/page', request);
  }

}
