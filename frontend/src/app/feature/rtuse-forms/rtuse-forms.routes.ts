import {Routes} from '@angular/router';
import {FormViewPage} from './pages/form-view-page/form-view-page';


export const FORM_VIEWS_ROUTES: Routes = [
  {path:'', redirectTo: 'forms/prioritization', pathMatch: 'full'},
  {path: 'forms/:type', component: FormViewPage, data: {breadcrumb: 'forms'}},
];
