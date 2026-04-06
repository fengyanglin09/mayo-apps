import {inject, Injectable} from '@angular/core';
import { Observable } from 'rxjs';
import {ApiClientService} from '../../../core/http/api-client.service';
import {DivisionDto, LaboratoryDto, SiteDto} from '../../../shared/models/laboratory.model';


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

  getSites(active: boolean = true): Observable<SiteDto[]> {
    return this.apiClient.get<SiteDto[]>(`${this.baseUrl}/sites`, {
      params: { active: String(active) }
    });
  }

  /**
   * Fetch divisions for a specific site id (active divisions expected).
   */
  getDivisionsBySite(siteId: number): Observable<DivisionDto[]> {
    return this.apiClient.get<DivisionDto[]>(`${this.baseUrl}/divisions/by-site`, {
      params: { siteId: String(siteId) }
    });
  }

  /**
   * Fetch active laboratories for a specific division id.
   */
  getLaboratoriesByDivision(divisionId: number): Observable<LaboratoryDto[]> {
    return this.apiClient.get<LaboratoryDto[]>(`${this.baseUrl}/laboratories/by-division`, {
      params: { divisionId: String(divisionId) }
    });
  }
}
