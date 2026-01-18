import { Injectable } from '@angular/core';
import {Observable, of} from 'rxjs';
import {environment} from '../../../environments/environment';
import {AppConfiguration} from '../../shared/models/appApi.model';

@Injectable({
  providedIn: 'root',
})
export class AppConfigurationService {

  configuration: AppConfiguration = {
    applicationName: '',
    baseUrl: '',
    environmentName: 'development',
    environmentRibbonVisible: false,

    applicationFooter: {
      leftContent: ''
    }
  }

  constructor() {
  }

  // getConfiguration(): Observable<AppConfiguration> {
  //   return of({
  //     applicationName: 'MQML Showcase',
  //     applicationDescription: 'Showcase for the MQML Angular library',
  //     baseUrl: environment.baseUrl,
  //     environmentName: 'Demo',
  //     environmentRibbonVisible: true,
  //     sessionMonitor: {
  //       enabled: false,
  //       idleDuration: 30 * 60, // 30 minutes,
  //       debug: true
  //     },
  //     applicationFooter: {
  //       leftContent: '<span>Please contact the App developers to report any bugs or improvements</span>'
  //     }
  //   });
  // }

  clearCache(): void {
    window.localStorage.clear();
    console.debug('Cache cleared successfully...');
    window.location.reload();
  }

}
