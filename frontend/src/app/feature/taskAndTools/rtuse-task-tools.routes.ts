import {Routes} from '@angular/router';
import {FormDropbox} from './pages/form-dropbox/form-dropbox';
import {MyWorkload} from './pages/my-workload/my-workload';
import {AdvancedSearchPage} from './pages/advanced-search-page/advanced-search-page';
import {LetterTemplate} from './pages/letter-template/letter-template';
import {DialogRoute} from '../../shared';
import {LetterTemplateEditor} from './components/letter-template-editor/letter-template-editor';


export const APP_TASK_TOOLS_ROUTES: Routes = [
  {path: 'form-dropbox', component: FormDropbox, pathMatch: 'full',
  data: {
    breadcrumbs: [
      {label: 'tasks-and-tools: form dropbox', link: ['tasks-and-tools', 'form-dropbox']}
    ]
  }
  },
  {path: 'my-workload', component: MyWorkload, pathMatch: 'full',
    data: {
      breadcrumbs: [
        {label: 'tasks-and-tools: my-workload', link: ['tasks-and-tools', 'my-workload']}
      ]
    }
  },
  {path: 'advanced-search', component: AdvancedSearchPage, pathMatch: 'full',
    data: {
      breadcrumbs: [
        {label: 'tasks-and-tools: advanced-search', link: ['tasks-and-tools', 'advanced-search']}
      ]
    }
  },
  {
    path: 'letter-template', component: LetterTemplate, pathMatch: 'prefix',
          data: {
            breadcrumbs: [
              {label: 'tasks-and-tools: letter-template', link: ['tasks-and-tools', 'letter-template']}
            ]
          },
           children: [
             {
               path: 'template/:mode/:templateId', component: DialogRoute, pathMatch: 'full',
                data: {
                  dialog: {
                    component: LetterTemplateEditor,
                    header: 'Letter Template',
                    width: '800px',
                    closeTo: '/tasks-and-tools/letter-template'
                  },
                  refreshKey: 'response-letter-template',
                  breadcrumbs: [
                    {label: 'letter-template: template-editor', link: []}
                  ]
                }
             }
           ]
  }
]
