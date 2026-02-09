import {Routes} from '@angular/router';
import {FormViewPage} from './pages/form-view-page/form-view-page';
import {FormDetailPage} from './pages/form-detail-page/form-detail-page';


export const FORM_VIEWS_ROUTES: Routes = [
  {path:'', redirectTo: 'forms/prioritization', pathMatch: 'full'},
  {path: 'forms/:type', component: FormViewPage, data: {breadcrumb: 'forms'}},
  {path: 'forms-detail/:trackId', component: FormDetailPage, data: {breadcrumb: 'forms/form-detail'}},
];
