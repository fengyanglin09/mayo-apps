import { Injectable } from '@angular/core';
import {Observable, of} from 'rxjs';
import {environment} from '../../../environments/environment';
import {AppConfiguration} from '../layout/models/app.configuration.model';


@Injectable({
  providedIn: 'root',
})
export class AppConfigurationService {

  configuration: AppConfiguration = {
    applicationName: 'RTU',
    baseUrl: '',
    environmentName: 'development',
    environmentRibbonVisible: false,

    applicationFooter: {
      leftContent: ''
    }
  }

  constructor() {
  }

  getConfiguration(): Observable<AppConfiguration> {

    // return this.applicationService.fetchEnvironmentInfo()
    //   .pipe(
    //     map(info=> {
    //       return {
    //         baseUrl: environment.baseUrl,
    //         applicationName: this.title.getTitle(),
    //         environmentName: info.environment,
    //         environmentRibbonVisible: info.environmentRibbon ??= true,
    //         sessionMonitor: {
    //           enabled: true,
    //           idleDuration: 120 * 60 // 2 hours
    //         },
    //         applicationFooter: {
    //           leftContent: `<span> For immediate assistance, call Help Desk (4-5500) and reference ${this.title.getTitle()} (System ID: ${this.applicationCI}). Otherwise, <a target="_new" href="https://mcsm.service-now.com/serviceconnect?id=sc_cat_item_guide&amp;sys_id=5d3aa41387cacd900d4011783cbb359c&amp;sysparm_category=3c0d800bdb0560d49986166e1396190a" class="underline text-blue-600 font-medium">Submit a Ticket</a></span>`,
    //           rightContent: `© ${new Date().getFullYear()} Mayo Foundation for Medical Education and Research. All rights reserved.`
    //         }
    //       }
    //     })
    //   );

    return of({
      baseUrl: "",
      applicationName: "RTUSE",
      environmentName: "Dev",
      environmentRibbonVisible: true,
      sessionMonitor: {
        enabled: true,
        idleDuration: 120 * 60 // 2 hours
      },
      applicationFooter: {
        leftContent: ``,
        rightContent: ``
      }
    })
  }

  clearCache(): void {
    window.localStorage.clear();
    console.debug('Cache cleared successfully...');
    window.location.reload();
  }

}
