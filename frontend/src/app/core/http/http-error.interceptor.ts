import { HttpInterceptorFn } from '@angular/common/http';
import {inject} from "@angular/core";
import {HttpErrorHandlerService} from "./http-error-handler.service";
import {catchError} from "rxjs";
import {Router} from '@angular/router';
import {AppAuthenticationService} from '../services/app-authentication';

let redirecting = false;

export const httpErrorInterceptor: HttpInterceptorFn = (req, next) => {
    const errorHandler = inject(HttpErrorHandlerService);
    const router = inject(Router);
    const authService = inject(AppAuthenticationService);


    //next(req) returns an Observable of the HTTP response stream
    return next(req).pipe(
        catchError(err => {

          const isAuthCheck =
            req.url.includes('/api/auth/authentication-status') ||
            req.url.includes('/api/auth/me');


          //1. user session expired or unauthenticated
          if (err.status === 401) {
            if(!redirecting){
              redirecting = true;
              router.navigate(['/appLogin']).finally(() => {
                redirecting = false;
              })
            }
          }

          //2. Backend unreachable / stalled/ network error
          else if (err.status === 0) {
            // Optional: only redirect for non-auth endpoints
            if (!isAuthCheck && !redirecting) {
              redirecting = true;
              router.navigate(['/appLogin']).finally(() => {
                redirecting = false;
              })
            }
          }

          return errorHandler.handle(err)

        })
    );
};
