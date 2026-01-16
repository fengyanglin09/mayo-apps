import {AfterViewInit, ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {StyleClass} from 'primeng/styleclass';
import {Avatar} from 'primeng/avatar';
import {ButtonDirective} from 'primeng/button';
import {Ripple} from 'primeng/ripple';
import {NgClass, NgForOf, NgIf} from '@angular/common';
import {AppSession} from '../../../../shared/models/appSession.model';
import {AppConfigurationService} from '../../../../core/services/app-configuration';
import {AppAuthenticationService} from '../../../../core/services/app-authentication';
import {AppConfiguration} from '../../models/app.configuration.model';
import {AppUser} from '../../../../shared/models/appUser.model';

@Component({
  selector: '[app-topbar-user]',
  imports: [
    StyleClass,
    Avatar,
    ButtonDirective,
    Ripple,
    NgIf,
    NgClass,
    NgForOf
  ],
  templateUrl: './app.topbar-user.html',
  standalone: true,
  styleUrl: './app.topbar-user.scss'
})
export class AppTopbarUser implements OnInit, AfterViewInit {
  userMenuItems: any = [{label: 'Profile', icon: 'fa-solid fa-user', routerLink: ['/profile']}];

  appSession?: AppSession;

  user?: AppUser;

  userPhotoUrl?: string;


  constructor(
    public appConfiguration: AppConfigurationService,
    public appAuthenticationService: AppAuthenticationService,
    private cdr: ChangeDetectorRef
  ) {

  }

  ngAfterViewInit(): void {
    this.appAuthenticationService.user$.subscribe((user) => {
      this.user = user;
      this.userPhotoUrl = this.appAuthenticationService.getUserPhoto(this.user as AppUser);
      this.cdr.detectChanges()

    })
    }

  ngOnInit(): void {

    }


  logout() {
    this.appAuthenticationService.logout();
  }


}
