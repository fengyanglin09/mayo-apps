import {inject, Injectable} from '@angular/core';
import {Observable} from 'rxjs';
import {RequestDto} from './detailed-form-page-models/request-dto.model';
import {RTUQuestionDto} from './detailed-form-page-models/rtu-question-dto.model';
import {LinkDto} from './detailed-form-page-models/link-dto.model';
import {DivisionDto, LaboratoryDto, SiteDto} from '../../../shared/models/laboratory.model';
import {ProductUseDefDto} from './detailed-form-page-models/product-use-def-dto.model';
import {CliaClassificationDefDto} from './detailed-form-page-models/clia-classification-def-dto.model';
import {InstrumentClassificationDefDto} from './detailed-form-page-models/instrument-classification-def-dto.model';
import {ApiClientService} from '../../../core/http/api-client.service';
import {RtuHeaderSectionDto} from './detailed-form-page-models/rut-detailedpage-headersection.model';


@Injectable({
  providedIn: 'root'
})
export class DetailedFormPageService {
  private readonly baseUrl = 'api/detailed-form';

  private apiClient = inject(ApiClientService);

  /** Get request by id */
  getRequestById(id: number): Observable<RequestDto> {
    return this.apiClient.get<RequestDto>(`${this.baseUrl}/request/${id}`);
  }

  /** Get all RTU questions */
  getAllRTUQuestions(): Observable<RTUQuestionDto[]> {
    return this.apiClient.get<RTUQuestionDto[]>(`${this.baseUrl}/rtu-questions`);
  }

  /** Get link by id and type */
  getLinkByIdAndType(id: number, type: string): Observable<LinkDto> {
    return this.apiClient.get<LinkDto>(`${this.baseUrl}/links/${id}/${type}`);
  }

  /** Get all sites */
  getAllSites(): Observable<SiteDto[]> {
    return this.apiClient.get<SiteDto[]>(`${this.baseUrl}/sites`);
  }

  /** Get all divisions */
  getAllDivisions(): Observable<DivisionDto[]> {
    return this.apiClient.get<DivisionDto[]>(`${this.baseUrl}/divisions`);
  }

  /** Get all laboratories */
  getAllLaboratories(): Observable<LaboratoryDto[]> {
    return this.apiClient.get<LaboratoryDto[]>(`${this.baseUrl}/laboratories`);
  }

  /** Get all product use defs */
  getAllProductUseDefs(): Observable<ProductUseDefDto[]> {
    return this.apiClient.get<ProductUseDefDto[]>(`${this.baseUrl}/product-use-defs`);
  }

  /** Get all CLIA classification defs */
  getAllCliaClassificationDefs(): Observable<CliaClassificationDefDto[]> {
    return this.apiClient.get<CliaClassificationDefDto[]>(`${this.baseUrl}/clia-classification-defs`);
  }

  /** Get all instrument classification defs */
  getAllInstrumentClassificationDefs(): Observable<InstrumentClassificationDefDto[]> {
    return this.apiClient.get<InstrumentClassificationDefDto[]>(`${this.baseUrl}/instrument-classification-defs`);
  }

  /** Get detailed form header section info by tracking number */
  getDetailedFormHeaderSectionInfo(formTrackingNumber: string): Observable<RtuHeaderSectionDto> {
    return this.apiClient.get<RtuHeaderSectionDto>(`${this.baseUrl}/header-section/${formTrackingNumber}`);
  }

  getFormByTrackingNumber(trackingNumber: string): Observable<any> {
    return this.apiClient.get<any>(`${this.baseUrl}/form-by-tracknumber/${trackingNumber}`);
  }
}
