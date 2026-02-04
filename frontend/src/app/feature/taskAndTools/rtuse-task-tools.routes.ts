import {Routes} from '@angular/router';
import {FormDropbox} from './pages/form-dropbox/form-dropbox';


export const APP_TASK_TOOLS_ROUTES: Routes = [
  {path: 'form-dropbox', component: FormDropbox, pathMatch: 'full'},
]
