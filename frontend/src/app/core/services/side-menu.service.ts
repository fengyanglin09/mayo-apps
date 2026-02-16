import {inject, Injectable} from '@angular/core';
import {MenuItem, MenuItemCommandEvent} from 'primeng/api';
import {ENVIRONMENT} from '../config/environment.token';

@Injectable({
  providedIn: 'root',
})
export class SideMenuService {

  private readonly env = inject(ENVIRONMENT);

  items: MenuItem[]= [
    // {
    //   separator: true
    // },
    {
      label: 'RTU Lists',
      items: [
        {
          label: 'Waiting List',
          icon: 'fa fa-list',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/prioritization']
        },
        {
          label: 'Active List',
          icon: 'fa fa-bolt',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/active']
        },
        {
          label: 'Licensing List',
          icon: 'fa fa-id-card',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/licensing']
        },
        {
          label: 'Cleared List',
          icon: 'fa fa-check-square',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/cleared']
        },
        {
          label: 'Taken-Off List',
          icon: 'fa fa-archive',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/forms/taken-off']
        }
      ]
    },
    {
      label: 'Tasks & Tools',
      items: [
        {
          label: 'My Workload',
          icon: 'fa fa-tasks',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/tasks-and-tools/my-workload']
        },
        {
          label: 'Advanced Search',
          icon: 'fa fa-search',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/404']
        },
        {
          label: 'Letter Template',
          icon: 'fa fa-envelope',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/404']
        },
        {
          label: 'RTU Form Dropbox',
          icon: 'fa fa-file-upload',
          // shortcut: '⌘+N',
          command(event: MenuItemCommandEvent) {
            // console.log('Menu item clicked');
          },
          routerLink:['/tasks-and-tools/form-dropbox']
        },

        {
          label: 'Api Documentation',
          icon: 'fa fa-book',
          // shortcut: '⌘+N',
          command: (event: MenuItemCommandEvent) => {

            if(this.env.production){
              window.open('/swagger-ui/index.html', '_blank');
            }
            else{
              window.open('http://localhost:8080/swagger-ui/index.html', '_blank');
            }
            // console.log('Menu item clicked');
            // if(this["env"].production){
            //   console.log(this["env"].production);
            // }
            // else{
            //   console.log(this["env"].production);
            // }

          },
          // routerLink:['swagger-ui/index.html']
        },
      ]
    },
    // {
    //   label: 'Managements',
    //   items: [
    //     {
    //       label: 'Sftp Integration',
    //       icon: 'fa fa-exchange-alt',
    //       // shortcut: '⌘+N',
    //       command(event: MenuItemCommandEvent) {
    //         // console.log('Menu item clicked');
    //       },
    //       routerLink:['/404']
    //     },
    //     {
    //       label: 'Users',
    //       icon: 'fa fa-users',
    //       // shortcut: '⌘+N',
    //       command(event: MenuItemCommandEvent) {
    //         // console.log('Menu item clicked');
    //       },
    //       routerLink:['/404']
    //     }
    //   ]
    // },
    {
      label: 'General',
      items: [
        {
          label: 'Users',
          icon: 'fa fa-users',
          // // shortcut: '⌘+N',
          // command(event: MenuItemCommandEvent) {
          //   // console.log('Menu item clicked');
          // },
          routerLink:['/generals/user-info']
        },
        {
          label: 'About',
          icon: 'fa fa-info-circle',
          // shortcut: '⌘+O'
          routerLink:['/generals/about-info']
        },
        {
          label: 'Division & Lab',
          icon: 'fa fa-flask',
          // badge: '2'
          routerLink:['/generals/divisions-labs']
        },
        // {
        //   label: 'Logout',
        //   icon: 'pi pi-sign-out',
        //   // shortcut: '⌘+Q'
        //   command: () => {
        //     // this.authService.logout();
        //   }
        // }
      ]
    },
    // {
    //   separator: true
    // }
  ];

}
