import {inject, Injectable} from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {ApiClientService} from '../../../core/http/api-client.service';
import {DivisionDto, LaboratoryDto} from '../../../shared/models/laboratory.model';


@Injectable({ providedIn: 'root' })
export class LabDivisionSiteService {
  private readonly baseUrl = 'api/lab-division-site';

  private apiClient = inject(ApiClientService);

  // constructor(private http: HttpClient) {}

  getLaboratories(active: boolean = true): Observable<LaboratoryDto[]> {
    return this.apiClient.get<LaboratoryDto[]>(`${this.baseUrl}/laboratories`, {
      params: { active: String(active) }
    });
  }

  getDivisions(active: boolean = true): Observable<DivisionDto[]> {
    return this.apiClient.get<DivisionDto[]>(`${this.baseUrl}/divisions`, {
      params: { active: String(active) }
    });
  }
}

