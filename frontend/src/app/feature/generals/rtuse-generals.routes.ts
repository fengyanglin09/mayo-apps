import {AboutInfo} from './pages/about-info/about-info';
import {DivisionAndLabs} from './pages/division-and-labs/division-and-labs';
import {Routes} from '@angular/router';
import {UserInfo} from './pages/user-info/user-info';


export const RTUSE_GENERALS_ROUTES: Routes = [

  {path: 'user-info', component: UserInfo, pathMatch: 'full',
    data: {
      breadcrumbs: [
        {label: 'generals: users', link: ['generals', 'user-info']}
      ]
    }
  },
  {path: 'about-info', component: AboutInfo, pathMatch: 'full',
    data: {
      breadcrumbs: [
        {label: 'generals: about', link: ['generals', 'about-info']}
      ]
    }
  },
  {path: 'divisions-labs', component: DivisionAndLabs, pathMatch: 'full',
    data: {
      breadcrumbs: [
        {label: 'generals: laboratories', link: ['generals', 'divisions-labs']}
      ]
    }
  },
];
