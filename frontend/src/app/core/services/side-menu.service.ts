import { Injectable } from '@angular/core';
import {MenuItem, MenuItemCommandEvent} from 'primeng/api';

@Injectable({
  providedIn: 'root',
})
export class SideMenuService {

  items: MenuItem[]= [
    // {
    //   separator: true
    // },
    {
      label: 'RTUSE Forms',
      items: [
        {
          label: 'lists to be prioritized',
          icon: 'pi pi-th-large',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/prioritization']
        },
        {
          label: 'Search',
          icon: 'pi pi-search',
          // shortcut: '⌘+S'
        }
      ]
    },
    {
      label: 'Components',
      items: [
        {
          label: 'Settings',
          icon: 'pi pi-cog',
          // shortcut: '⌘+O'
        },
        {
          label: 'Messages',
          icon: 'pi pi-inbox',
          badge: '2'
        },
        {
          label: 'Logout',
          icon: 'pi pi-sign-out',
          // shortcut: '⌘+Q'
          command: () => {
            // this.authService.logout();
          }
        }
      ]
    },
    // {
    //   separator: true
    // }
  ];

}
