import {inject, Injectable} from '@angular/core';
import {BehaviorSubject, Observable, shareReplay} from 'rxjs';
import {environment} from '../../../environments/environment';
import {AppConfiguration} from '../layout/models/app.configuration.model';
import {ApiClientService} from '../http/api-client.service';


interface AppProp {
  appName: string;
  version: string;
  environment: string;
  environmentRibbonVisible: boolean;
}

@Injectable({
  providedIn: 'root',
})
export class AppConfigurationService {

  private readonly baseUrl = 'api/app-configuration';
  private apiClient = inject(ApiClientService)

  private configurationSubject = new BehaviorSubject<AppConfiguration>({
    applicationName: 'RTU',
    baseUrl: '',
    environmentName: '',
    environmentRibbonVisible: false,
    appVersion: '',
    appRunningSince: new Date(),
    applicationFooter: {
      leftContent: ''
    }
  });

  configuration$ = this.configurationSubject.asObservable();

  updateConfiguration(config: Partial<AppConfiguration>): void {
    this.configurationSubject.next({
      ...this.configurationSubject.value,
      ...config
    });
  }

  constructor() {
    this.getConfiguration()
      .subscribe(configuration => {
        this.configurationSubject.next({
          ...this.configurationSubject.value,
          applicationName: configuration.appName,
          environmentName: configuration.environment,
          environmentRibbonVisible: configuration.environmentRibbonVisible,
          appVersion: configuration.version
        });
      });
  }

  getConfiguration(): Observable<AppProp> {

    return this.apiClient.get<AppProp>(`${this.baseUrl}/configurations`).pipe(shareReplay(1))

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

    // return of({
    //   baseUrl: "",
    //   applicationName: "RTUSE",
    //   environmentName: "Dev",
    //   environmentRibbonVisible: true,
    //   sessionMonitor: {
    //     enabled: true,
    //     idleDuration: 120 * 60 // 2 hours
    //   },
    //   applicationFooter: {
    //     leftContent: ``,
    //     rightContent: ``
    //   }
    // })
  }

  clearCache(): void {
    window.localStorage.clear();
    console.debug('Cache cleared successfully...');
    window.location.reload();
  }

}
