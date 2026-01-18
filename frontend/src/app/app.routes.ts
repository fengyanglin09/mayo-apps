import { Routes } from '@angular/router';
import {AppNotFound} from './feature/layout/pages/app-not-found/app-not-found';
import {AppLogin} from './feature/layout/pages/app-login/app-login';
import {AppError} from './feature/layout/pages/app-error/app-error';
import {authGuard} from './core/security/auth-guard-guard';
import {AppLayout} from './feature/layout/pages/app.layout/app.layout';
import {RtuseForms} from './feature/rtuse-forms/rtuse-forms';

export const routes: Routes = [
  {path: '', component: AppLayout,
    canActivate: [authGuard],
    canActivateChild: [authGuard],
    children:[
      {path:'', redirectTo: 'forms/prioritization', pathMatch: 'full'},
      {path: 'forms/:type', component: RtuseForms, data: {breadcrumb: 'forms'}},
    ]
  },
  {path: 'error', component: AppError},
  {path: 'appLogin', component: AppLogin},
  // {path: 'appLogout', component: AppLayout},
  {path: '**', component: AppNotFound}
];
