import {Component} from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {UntilDestroy} from '@ngneat/until-destroy';
import {ButtonDirective} from 'primeng/button';
import {Ripple} from 'primeng/ripple';
import {AppAuthenticationService} from '../../../../core/services/app-authentication';


@UntilDestroy()
@Component({
  selector: 'app-app-login',
  imports: [
    ButtonDirective,
    Ripple
  ],
  templateUrl: './app-login.html',
  standalone: true,
  styleUrl: './app-login.scss'
})
export class AppLogin {

  backgroundUrl: string = "/assets/images/landing.png";

  constructor(
              private route: ActivatedRoute,
              protected authenticationService: AppAuthenticationService,
              ) {
    // this.route.data
    //   .pipe(untilDestroyed(this))
    //   .subscribe({
    //     next: (data: any) => {
    //       if (data['backgroundUrl']) {
    //         this.backgroundUrl = data['backgroundUrl'];
    //       }
    //     },
    //     error: (error) => {
    //       console.error('Error retrieving landing page url.', error);
    //     }
    //   });
  }

  login(): void {
    // console.trace('AppAuthenticationService.login() called');
    this.authenticationService.login();
  }

}
