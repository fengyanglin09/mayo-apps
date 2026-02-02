import {AboutInfo} from './pages/about-info/about-info';
import {DivisionAndLabs} from './pages/division-and-labs/division-and-labs';
import {Routes} from '@angular/router';


export const RTUSE_GENERALS_ROUTES: Routes = [
  {path: 'about-info', component: AboutInfo, pathMatch: 'full' },
  {path: 'divisions-labs', component: DivisionAndLabs, pathMatch: 'full' },
];
