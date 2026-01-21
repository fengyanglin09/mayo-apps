import { Injectable } from '@angular/core';
import {AppSearchMenu, AppSearchMenuItem} from '../layout/components/app.topbar-search/app.tobar-search.model';
import {MenuItem} from 'primeng/api';
import {of} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class TopbarSearchService {

  getSearchMenu(): AppSearchMenu {
    return {
      selectedIndex: 0,
      menuItems: [
        {
          id: 'trackingNumber',
          label: 'Form Tracking Number',
          icon: 'fa-regular fa-file-lines',
          searchParam: 'trackingNumber',
          searchMatchMode: 'equals',
        },
        {
          id: 'testName',
          label: 'Test Name',
          icon: 'fa fa-flask',
          searchParam: 'testName',
          searchMatchMode: 'equals'
        },
        {
          id: 'consultantSiteName',
          label: 'Consultant Site',
          icon: 'fa-solid fa-building',
          searchMatchMode: 'equals',
          searchParam: 'consultantSiteName'
        },
        // {
        //   id: 'patientMpi',
        //   label: 'Patient MPI',
        //   icon: 'fa-solid fa-user',
        //   searchParam: 'patientMpi',
        //   searchMatchMode: 'equals',
        // },
        // {
        //   id: 'patientMrn',
        //   label: 'Patient MRN',
        //   icon: 'fa-solid fa-user',
        //   searchParam: 'patientMrn',
        //   searchMatchMode: 'equals'
        // }
      ],
      // onSearch: (searchTerm: string, menuItem: MenuItem) => {
      //   // this.onSearchSelected(menuItem as AppSearchMenuItem, searchTerm);
      //   return of(void 0);
      // }
    }
  };

}
