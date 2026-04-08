import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { ApiClientService } from '../../../core/http/api-client.service';
import { RequestOrigFormDto } from '../components/original-form/original-form.model';

@Injectable({
  providedIn: 'root'
})
export class OriginalFormService {
  private readonly baseUrl = 'api/original-form';

  private readonly apiClient = inject(ApiClientService);

  getByTrackingNumber(trackingNumber: string): Observable<RequestOrigFormDto> {
    return this.apiClient.get<RequestOrigFormDto>(`${this.baseUrl}/${trackingNumber}`);
  }
}