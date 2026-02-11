import {inject, Injectable} from '@angular/core';
import {Observable, of} from 'rxjs';
import { ApiClientService } from '../../../core/http/api-client.service';
import { AboutInfoModel } from './about-info-service.model';

@Injectable({
  providedIn: 'root',
})
export class AboutInfoService {

  private apiClient = inject(ApiClientService);

  getAboutInfo(): Observable<AboutInfoModel> {
    
    const info:AboutInfoModel = {
      dbUser: 'MFAD\WA06693',
      dbName: 'dlmp_rtu_dev',
      dbServer: 'ROEFDN827Q',
      dbVersion: 'Microsoft SQL Server 2019 (RTM-CU32-GDR) (KB5068404) - 15.0.4455.2 (X64) Oct 7 2025 21:10:15 Copyright (C) 2019 Microsoft Corporation Enterprise Edition: Core-based Licensing (64-bit) on Windows Server 2019 Standard 10.0 <X64> (Build 17763: ) (Hypervisor)',
      appServer: 'V5102066',
      appBuildNumber: '(Default)0000.00.00.00.00'
    }
    return of(info);
    //return this.apiClient.get<AboutInfoModel>('api/about/info');
  }

}
