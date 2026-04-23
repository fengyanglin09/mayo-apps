import {Routes} from '@angular/router';
import {FormViewPage} from './pages/form-view-page/form-view-page';
import {FormDetailPage} from './pages/form-detail-page/form-detail-page';
import {FormDetailHeaderSection} from './components/form-detail-header-section/form-detail-header-section';
import {FormDetailBodySection} from './components/form-detail-body-section/form-detail-body-section';
import {FormDetailStatusChange} from './components/form-detail-status-change/form-detail-status-change';
import {FormDetailResponseLetter} from './components/form-detail-response-letter/form-detail-response-letter';
import {OriginalForm} from './components/original-form/original-form';
import {FormDetailBodyEditSection} from './components/form-detail-body-edit-section/form-detail-body-edit-section';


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
      }
    },
    children: [
      {
       path: '',
       redirectTo: 'header-section',
       pathMatch: 'full'
      },
      {
        path: 'header-section', component: FormDetailHeaderSection,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `header-section`, link: ['forms', p.type, 'forms-detail', p.trackId, 'header-section']},
            ]
          }
        }
      },
      {
        path: 'body-section/edit', component: FormDetailBodyEditSection,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `body-section-edit`, link: ['forms', p.type, 'forms-detail', p.trackId, 'body-section', 'edit']},
            ]
          }
        }
      },
      {
        path: 'body-section', component: FormDetailBodySection,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `body-section`, link: ['forms', p.type, 'forms-detail', p.trackId, 'body-section']},
            ]
          }
        }
      },
      {
        path: 'status-section', component: FormDetailStatusChange,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `status-section`, link: ['forms', p.type, 'forms-detail', p.trackId, 'status-section']},
            ]
          }
        }
      },
      {
        path: 'original-form-section', component: OriginalForm,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `original-form-section`, link: ['forms', p.type, 'forms-detail', p.trackId, 'original-form-section']},
            ]
          }
        }
      },
      {
        path: 'response-letter-section', component: FormDetailResponseLetter,
        data: {
          breadcrumbs: (p: any) => {
            return [
              {label: `form: ${p.type}`, link: ['forms', p.type]},
              {label: `form: ${p.trackId}`, link: ['forms', p.type, 'forms-detail', p.trackId]},
              {label: `response-letter-section`, link: ['forms', p.type, 'forms-detail', p.trackId, 'response-letter-section']},
            ]
          }
        }
      }
    ]
  }
];
