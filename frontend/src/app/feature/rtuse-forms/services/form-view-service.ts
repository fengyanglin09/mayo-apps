import {inject, Injectable} from '@angular/core';
import {ApiClientService} from '../../../core/http/api-client.service';

@Injectable({
  providedIn: 'root',
})
export class FormViewService {

  private apiClient = inject(ApiClientService);



}
