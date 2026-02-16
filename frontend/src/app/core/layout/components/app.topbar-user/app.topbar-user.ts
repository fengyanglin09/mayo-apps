import {AfterViewInit, ChangeDetectorRef, Component, ElementRef, HostListener, OnInit, ViewChild} from '@angular/core';
import {Avatar} from 'primeng/avatar';
import {ButtonDirective} from 'primeng/button';
import {Ripple} from 'primeng/ripple';
import {AsyncPipe, NgClass, NgForOf, NgIf} from '@angular/common';
import {AppSession} from '../../../../shared/models/appSession.model';
import {AppConfigurationService} from '../../../../core/services/app-configuration';
import {AppAuthenticationService} from '../../../../core/services/app-authentication';
import {AppUser} from '../../../../shared/models/appUser.model';
import {AppConfiguration} from '../../models/app.configuration.model';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';


@UntilDestroy()
@Component({
  selector: '[app-topbar-user]',
  imports: [
    Avatar,
    ButtonDirective,
    Ripple,
    NgIf,
    NgClass,
    NgForOf,
    AsyncPipe
  ],
  templateUrl: './app.topbar-user.html',
  standalone: true,
  styleUrl: './app.topbar-user.scss'
})
export class AppTopbarUser implements OnInit, AfterViewInit {

  @ViewChild('userMenuRoot', { static: true }) userMenuRoot!: ElementRef<HTMLElement>;
  @ViewChild('userMenuPanel', { static: true }) userMenuPanel!: ElementRef<HTMLElement>;

  protected environmentRibbonVisible: boolean = false;

  toggleUserMenu(event: MouseEvent) {
    event.stopPropagation();

    const panel = this.userMenuPanel.nativeElement;
    panel.classList.toggle('hidden');
  }

  private hideUserMenu() {
    this.userMenuPanel.nativeElement.classList.add('hidden');
  }

  @HostListener('document:click', ['$event'])
  onDocumentClick(event: MouseEvent) {
    const root = this.userMenuPanel.nativeElement;
    const target = event.target as Node;

    // If click is outside the root wrapper, close it
    if (!root.contains(target)) {
      this.hideUserMenu();
    }
  }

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

    this.appConfiguration.configuration$
      .pipe(untilDestroyed(this))
      .subscribe((configuration: AppConfiguration) => {
      this.environmentRibbonVisible = configuration.environmentRibbonVisible;
      this.cdr.detectChanges();
    })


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
