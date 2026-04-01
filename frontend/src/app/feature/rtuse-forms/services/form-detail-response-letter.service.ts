import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiClientService } from '../../../core/http/api-client.service';
import {GeneratedResponseLetter} from './detailed-form-page-models/generated-response-letter.model';


@Injectable({
  providedIn: 'root',
})
export class FormDetailResponseLetterService {
  private readonly baseUrl = 'api/generated-response-letters';

  private apiClient = inject(ApiClientService);

  getGeneratedResponseLetters(): Observable<GeneratedResponseLetter[]> {
    return this.apiClient.get<GeneratedResponseLetter[]>(this.baseUrl);
  }

  getGeneratedResponseLettersByFormId(formId: number): Observable<GeneratedResponseLetter[]> {
    return this.apiClient.get<GeneratedResponseLetter[]>(`${this.baseUrl}/form/${formId}`);
  }

  addGeneratedResponseLetter(letter: GeneratedResponseLetter): Observable<GeneratedResponseLetter> {
    return this.apiClient.post<GeneratedResponseLetter>(this.baseUrl, letter);
  }

  updateGeneratedResponseLetter(id: number, updatedLetter: GeneratedResponseLetter): Observable<GeneratedResponseLetter> {
    return this.apiClient.put<GeneratedResponseLetter>(`${this.baseUrl}/${id}`, updatedLetter);
  }

  deleteGeneratedResponseLetter(id: number): Observable<void> {
    return this.apiClient.delete<void>(`${this.baseUrl}/${id}`);
  }
}
