import {inject, Injectable} from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {AppUser} from '../../../shared/models/appUser.model';
import {ApiClientService} from '../../../core/http/api-client.service';


@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly apiUrl = 'api/users';

  private apiClient = inject(ApiClientService);


  getUserByLanId(lanId: string): Observable<AppUser> {
    return this.apiClient.get<AppUser>(`${this.apiUrl}/${lanId}`);
  }

  getAllUsers(): Observable<AppUser[]> {
    return this.apiClient.get<AppUser[]>(this.apiUrl);
  }
}

