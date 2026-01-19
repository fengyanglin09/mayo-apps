import { Routes } from '@angular/router';
import {authGuard} from './core/security/auth-guard-guard';
import {AppLayout} from './core/layout/pages/app.layout/app.layout';
import {AppError} from './core/layout/pages/app-error/app-error';
import {AppLogin} from './core/layout/pages/app-login/app-login';
import {AppNotFound} from './core/layout/pages/app-not-found/app-not-found';
import {FormViewPage} from './feature/rtuse-forms/pages/form-view-page/form-view-page';


export const routes: Routes = [
  {path: '', component: AppLayout,
    canActivate: [authGuard],
    canActivateChild: [authGuard],
    children:[
      {path:'', redirectTo: 'forms/prioritization', pathMatch: 'full'},
      {path: 'forms/:type', component: FormViewPage, data: {breadcrumb: 'forms'}},
    ]
  },
  {path: 'error', component: AppError},
  {path: 'appLogin', component: AppLogin},
  {path: '**', component: AppNotFound}
];
