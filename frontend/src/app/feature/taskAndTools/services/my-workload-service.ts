import {inject, Injectable} from '@angular/core';
import {ApiClientService} from '../../../core/http/api-client.service';
import {HttpParams} from '@angular/common/http';
import {Observable} from 'rxjs';
import {FormViewRow} from '../../rtuse-forms/services/form-view-service.model';

@Injectable({
  providedIn: 'root',
})
export class MyWorkloadService {

  private baseUrl = 'api/form-views';
  private apiClient = inject(ApiClientService);

  getAllFormsWithRegulatoryAssigned(): Observable<FormViewRow[]> {
    return this.apiClient.post(`${this.baseUrl}/regulatory-assigned`, {});
  }

  getAllFormsByCurrentUserAndTypeWithMonitorApp(type: string): Observable<FormViewRow[]> {


    const formData = new FormData();
    formData.append('type', type);
    return this.apiClient.post(`${this.baseUrl}/by-user-type-monitor-app`, formData);
  }

  getAllFormsByCurrentUserAndTypeAndPhase(type: string, phase: string): Observable<FormViewRow[]> {


    const formData = new FormData();
    formData.append('type', type);
    formData.append('phase', phase);

    return this.apiClient.post(`${this.baseUrl}/by-user-type-phase`, formData);
  }

}
