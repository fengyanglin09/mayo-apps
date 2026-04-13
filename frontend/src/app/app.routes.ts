import {Routes} from '@angular/router';
import {authGuard} from './core/security/auth-guard-guard';
import {AppLayout} from './core/layout/pages/app.layout/app.layout';
import {AppError} from './core/layout/pages/app-error/app-error';
import {AppLogin} from './core/layout/pages/app-login/app-login';
import {AppNotFound} from './core/layout/pages/app-not-found/app-not-found';


export const routes: Routes = [
  {path: '', component: AppLayout,
    canActivate: [authGuard],
    canActivateChild: [authGuard],
    children:[
      {path:'', loadChildren: () => import('./feature/rtuse-forms/rtuse-forms.routes').then(m => m.FORM_VIEWS_ROUTES)},
      {path: 'generals', loadChildren: () => import('./feature/generals/rtuse-generals.routes').then(m => m.RTUSE_GENERALS_ROUTES)},
      {path: 'tasks-and-tools', loadChildren: () => import('./feature/taskAndTools/rtuse-task-tools.routes').then(m => m.APP_TASK_TOOLS_ROUTES)},
    ]
  },
  {path: 'appError', component: AppError},
  {path: 'appLogin', component: AppLogin},
  {path: '**', component: AppNotFound}
];
