import {Routes} from '@angular/router';
import {FormViewPage} from './pages/form-view-page/form-view-page';
import {FormDetailPage} from './pages/form-detail-page/form-detail-page';


export const FORM_VIEWS_ROUTES: Routes = [
  {path:'', redirectTo: 'forms/prioritization', pathMatch: 'full'},
  {
    path: 'forms/:type',
    component: FormViewPage,
    data: { breadcrumbs: (p:any) =>{
        return [
          {label: `form: ${p.type}`, link: ['forms', p.type] }
        ]
      } }
  },

  {
    path: 'forms/:type/forms-detail/:trackId',
    component: FormDetailPage,
    data: { breadcrumbs: (p:any) =>{
        return [
          {label: `form: ${p.type}`, link: ['forms', p.type] },
          {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId] }
        ]
      } }
  }
];
