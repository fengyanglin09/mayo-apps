import {inject, Injectable} from '@angular/core';
import {Observable} from 'rxjs';

import {ApiClientService} from '../../../core/http/api-client.service';
import {ResponseLetterRow} from './response-letter.model';
import {PageRequest} from '../../../shared/models/pageRequest.model';
import {PageResponse} from '../../../shared/models/pageResponse.model';

@Injectable({ providedIn: 'root' })
export class ResponseLetterService {
  private readonly baseUrl = 'api/response-letters';

  private apiClient = inject(ApiClientService);

  getAll(): Observable<ResponseLetterRow[]> {
    return this.apiClient.get<ResponseLetterRow[]>(`${this.baseUrl}`);
  }

  getById(id: number): Observable<ResponseLetterRow> {
    return this.apiClient.get<ResponseLetterRow>(`${this.baseUrl}/${id}`);
  }

  create(dto: ResponseLetterRow): Observable<ResponseLetterRow> {
    return this.apiClient.post<ResponseLetterRow>(`${this.baseUrl}`, dto);
  }

  update(id: number, dto: ResponseLetterRow): Observable<ResponseLetterRow> {
    return this.apiClient.put<ResponseLetterRow>(`${this.baseUrl}/${id}`, dto);
  }

  activate(id: number): Observable<ResponseLetterRow> {
    return this.apiClient.post<ResponseLetterRow>(`${this.baseUrl}/${id}/activate`, {});
  }

  deactivate(id: number): Observable<ResponseLetterRow> {
    return this.apiClient.post<ResponseLetterRow>(`${this.baseUrl}/${id}/deactivate`, {});
  }

  getPaginatedResponseLetters(request: PageRequest): Observable<PageResponse<ResponseLetterRow>> {
    return this.apiClient.post<PageResponse<any>>(`${this.baseUrl}/page`, request);
  }

}

