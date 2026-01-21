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
          label: 'Waiting List',
          icon: 'pi pi-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/prioritization']
        },
        {
          label: 'Active List',
          icon: 'pi pi-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/active']
        },
        {
          label: 'Licensing List',
          icon: 'pi pi-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/licensing']
        },
        {
          label: 'Cleared List',
          icon: 'pi pi-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/cleared']
        },
        {
          label: 'Taken-Off List',
          icon: 'pi pi-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/taken-off']
        },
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
