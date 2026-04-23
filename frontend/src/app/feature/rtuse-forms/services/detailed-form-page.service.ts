import {inject, Injectable} from '@angular/core';
import {map, Observable} from 'rxjs';
import {RequestDto} from './detailed-form-page-models/request-dto.model';
import {RTUQuestionDto} from './detailed-form-page-models/rtu-question-dto.model';
import {LinkDto} from './detailed-form-page-models/link-dto.model';
import {DivisionDto, LaboratoryDto, SiteDto} from '../../../shared/models/laboratory.model';
import {ProductUseDefDto} from './detailed-form-page-models/product-use-def-dto.model';
import {CliaClassificationDefDto} from './detailed-form-page-models/clia-classification-def-dto.model';
import {InstrumentClassificationDefDto} from './detailed-form-page-models/instrument-classification-def-dto.model';
import {ApiClientService} from '../../../core/http/api-client.service';
import {RtuDetailPageHeaderSectionDto} from './detailed-form-page-models/rut-detail-page-header-section.model';
import {
  RtuDetailPagePhaseHistoryDto,
  RtuDetailPageStatusSectionDto
} from './detailed-form-page-models/rtu-detail-page-status-section.dto';
import {RequestOrigFormDto} from './detailed-form-page-models/request-orig-form-dto.model';
import {RtuDetailPageBodySectionDto} from './detailed-form-page-models/rtu-detail-page-body-section.dto';
import {RtuDetailPageBodyEditDto} from './detailed-form-page-models/rtu-detail-page-body-edit.dto';
import {convertDateFields} from '../../../shared';
import {HttpParams} from '@angular/common/http';
import {PageResponse} from '../../../shared/models/pageResponse.model';
import {TimeLineResponse} from '../../../shared/models/timelineEvent.model';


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

  getFormByTrackingNumber(trackingNumber: string): Observable<any> {
    return this.apiClient.get<any>(`${this.baseUrl}/form-by-tracknumber/${trackingNumber}`);
  }

  getOriginalFormByTrackingNumber(trackingNumber: string): Observable<RequestOrigFormDto> {
    return this.apiClient.get<RequestOrigFormDto>(`${this.baseUrl}/original-form/${trackingNumber}`);
  }

  getDetailedFormBodySectionInfo(formTrackingNumber: string): Observable<RtuDetailPageBodySectionDto> {
    return this.apiClient.get<RtuDetailPageBodySectionDto>(`${this.baseUrl}/body-section/${formTrackingNumber}`);
  }

  getDetailedFormBodyEditInfo(formTrackingNumber: string): Observable<RtuDetailPageBodyEditDto> {
    return this.apiClient.get<RtuDetailPageBodyEditDto>(`${this.baseUrl}/body-edit/${formTrackingNumber}`);
  }

  updateDetailedFormBodyEditInfo(dto: RtuDetailPageBodyEditDto, formTrackingNumber: string): Observable<RtuDetailPageBodyEditDto> {
    return this.apiClient.put<RtuDetailPageBodyEditDto>(`${this.baseUrl}/body-edit/${formTrackingNumber}`, dto);
  }

  /** Get detailed form header section info by tracking number */
  getDetailedFormHeaderSectionInfo(formTrackingNumber: string): Observable<RtuDetailPageHeaderSectionDto> {
    return this.apiClient.get<RtuDetailPageHeaderSectionDto>(`${this.baseUrl}/header-section/${formTrackingNumber}`)
      .pipe(
        map(data => convertDateFields(data, ['submissionInfoSubmittedDate','submissionInfoCompletionDate'])

      ));
  }


  /**
   * Update header section info.
   * Converts Date fields to ISO strings before sending.
   */
  updateDetailedFormHeaderSectionInfo(dto: RtuDetailPageHeaderSectionDto, formTrackingNumber: string): Observable<RtuDetailPageHeaderSectionDto> {
    // Build a payload without mutating original dto
    const payload: any = {
      ...dto,
      submissionInfoSubmittedDate: dto.submissionInfoSubmittedDate
        ? (dto.submissionInfoSubmittedDate.toISOString()) // if already string
        : null,
      submissionInfoCompletionDate: dto.submissionInfoCompletionDate
        ? (dto.submissionInfoCompletionDate.toISOString())
        : null,
      // If mergedRtuFormList items contain date-like fields, convert them here as well.
      mergedRtuFormList: (() => {
        const list = dto.mergedRtuFormList ?? [];
        const seen = new Set<string>();
        return list.map(m => ({ ...m })).filter(m => {
          const key = (m as any).id ?? (m as any).trackingNumber ?? JSON.stringify(m);
          if (seen.has(String(key))) return false;
          seen.add(String(key));
          return true;
        });
      })()
    };

    return this.apiClient.put<RtuDetailPageHeaderSectionDto>(`${this.baseUrl}/header-section/${formTrackingNumber}`, payload)
      .pipe(
        map(data => convertDateFields(data, ['submissionInfoSubmittedDate','submissionInfoCompletionDate'])
      ));
  }

  /** Get detailed form status section info by tracking number */
  getDetailedFormStatusSectionInfo(formTrackingNumber: string): Observable<RtuDetailPageStatusSectionDto>{
    return this.apiClient.get<RtuDetailPageStatusSectionDto>(`${this.baseUrl}/status-section/${formTrackingNumber}`)
      .pipe(
        map(data =>
           convertDateFields(data, ['finalDispositionDate','licensingCompletionDate'])
        )
      )
  }

  /** Update detailed form status station */

  updateDetailedFormStatusSectionInfo( dto: RtuDetailPageStatusSectionDto, formTrackingNumber: string): Observable<RtuDetailPageStatusSectionDto>{
    return this.apiClient.put<RtuDetailPageStatusSectionDto>(`${this.baseUrl}/status-section/${formTrackingNumber}`, dto)
    .pipe(
      map(data => convertDateFields(data, ['finalDispositionDate','licensingCompletionDate']))
    )
  }

  /**
   * get all phase history in descending order
   * */

  getDetailedFormPhaseHistory(trackingNumber: string, offset: number, limit: number): Observable<TimeLineResponse<RtuDetailPagePhaseHistoryDto>>{
    const params = new HttpParams()
      .set('trackingNumber', trackingNumber)
      .set('offset', offset.toString())
      .set('limit', limit.toString());

    return this.apiClient.get<TimeLineResponse<RtuDetailPagePhaseHistoryDto>>(
      `${this.baseUrl}/status-section/phase-history`, {params: params}
    )

  }

}
