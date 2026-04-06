import {Component, computed, inject, ViewChild} from '@angular/core';
import {NavigationCancel, NavigationEnd, NavigationError, NavigationStart, Router, RouterOutlet} from '@angular/router';
import {AsyncPipe, NgClass} from '@angular/common';
import {LayoutService} from '../../services/layout.service';
import {AppFooter} from '../../components/app.footer/app.footer';
import {AppTopbar} from '../../components/app.topbar/app.topbar';
import {AppSidebarMenu} from '../../components/app.sidebar-menu/app.sidebar-menu';
import {AppEnvironmentRibbon} from '../../components/app.environment-ribbon/app.environment-ribbon';
import {AppConfigurationService} from '../../../services/app-configuration';
import {AppBreadcrumb} from '../../components/app.breadcrumb/app.breadcrumb';
import {Toast} from 'primeng/toast';
import {LoadingOverlay} from '../../../../shared/ui/loading-overlay/loading-overlay';
import {filter} from 'rxjs';
import {LoadingSignal} from '../../../../shared';


@Component({
  selector: 'app-layout',
  imports: [
    RouterOutlet,
    NgClass,
    AppFooter,
    AppTopbar,
    AppSidebarMenu,
    AppEnvironmentRibbon,
    AppBreadcrumb,
    AsyncPipe,
    Toast,
    LoadingOverlay,

  ],
  templateUrl: './app.layout.html',
  standalone: true,
  styleUrl: './app.layout.scss'
})
export class AppLayout {

  protected environmentName: string = '';

  @ViewChild(AppSidebarMenu, {static: true}) sidebarMenu!: AppSidebarMenu;

  private readonly router = inject(Router);
  private readonly loading = inject(LoadingSignal);

  constructor(
    public layoutService: LayoutService,
    public appConfiguration: AppConfigurationService,
  ) {

    this.router.events
      .pipe(
        filter(event =>
          event instanceof NavigationStart ||
          event instanceof NavigationEnd ||
          event instanceof NavigationCancel ||
          event instanceof NavigationError
        )
      )
      // .subscribe(event => {
      //   if (event instanceof NavigationStart) {
      //     this.loading.show('Loading page...');
      //
      //   } else {
      //     setTimeout(()=> {this.loading.hide()},500);
      //   }
      // });

  }




  containerClass = computed(() => {
    const layoutConfig = this.layoutService.layoutConfig();
    const layoutState = this.layoutService.layoutState();

    return {
      'layout-overlay': layoutConfig.menuMode === 'overlay',
      'layout-static': layoutConfig.menuMode === 'static',
      'layout-slim': layoutConfig.menuMode === 'slim',
      'layout-slim-plus': layoutConfig.menuMode === 'slim-plus',
      'layout-horizontal': layoutConfig.menuMode === 'horizontal',
      'layout-reveal': layoutConfig.menuMode === 'reveal',
      'layout-drawer': layoutConfig.menuMode === 'drawer',
      'layout-sidebar-dark': layoutConfig.darkTheme,
      'layout-static-inactive': layoutState.staticMenuDesktopInactive && layoutConfig.menuMode === 'static',
      'layout-overlay-active': layoutState.overlayMenuActive,
      'layout-mobile-active': layoutState.staticMenuMobileActive,
      'layout-topbar-menu-active': layoutState.topbarMenuActive,
      'layout-menu-profile-active': layoutState.rightMenuActive,
      'layout-sidebar-active': layoutState.sidebarActive,
      'layout-sidebar-anchored': layoutState.anchored,
      [`layout-topbar-${layoutConfig.topbarTheme}`]: true,
      [`layout-menu-${layoutConfig.menuTheme}`]: true,
      [`layout-menu-profile-${layoutConfig.menuProfilePosition}`]: true
    };
  });


}
