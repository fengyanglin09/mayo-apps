import {inject, Injectable} from '@angular/core';
import {Observable} from 'rxjs';
import {ApiClientService} from '../../core/http/api-client.service';
import {GraphUserDto} from '../models/appUser.model';

@Injectable({
  providedIn: 'root',
})
export class GraphUserService {

  private readonly baseUrl = `api/graph-users`;

  private apiClient = inject(ApiClientService);

  /**
   * getByLanId - Retrieves a Graph user by their LAN ID.
   *
   */
  getByLanId(lanId: string):Observable<GraphUserDto> {
    const url = `${this.baseUrl}/lanid/${encodeURIComponent(lanId)}`;
    return this.apiClient.get(url);
  }
}
