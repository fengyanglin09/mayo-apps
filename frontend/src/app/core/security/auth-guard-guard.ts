import {CanActivateFn, Router} from '@angular/router';
import {inject} from '@angular/core';
import {AppAuthenticationService} from '../services/app-authentication';
import {map} from 'rxjs';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);

  const authService = inject(AppAuthenticationService);

  // console.log('authGuard route:', state.url);

  return authService.auth$.pipe(
    map(isAuth => {
      if (!isAuth) {
        router.navigate(['/appLogin']);
        return false;
      }
      return true;
    })
  );
};
