import {Routes} from '@angular/router';
import {FormDropbox} from './pages/form-dropbox/form-dropbox';
import {MyWorkload} from './pages/my-workload/my-workload';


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
]
