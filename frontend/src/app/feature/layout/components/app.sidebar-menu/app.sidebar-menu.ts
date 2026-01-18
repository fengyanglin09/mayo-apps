import {Component, effect, OnInit} from '@angular/core';
import {Drawer} from 'primeng/drawer';
import {LayoutService} from '../../services/layout.service';
import {MenuItem, MenuItemCommandEvent, PrimeTemplate} from 'primeng/api';
import {Menu} from 'primeng/menu';
import {Badge} from 'primeng/badge';
import {Ripple} from 'primeng/ripple';
import {RouterLink} from '@angular/router';


@Component({
  selector: '[app-sidebar-menu]',
  imports: [
    Drawer,
    Menu,
    Badge,
    Ripple,
    PrimeTemplate,
    RouterLink
  ],
  templateUrl: './app.sidebar-menu.html',
  standalone: true,
  styleUrl: './app.sidebar-menu.scss'
})
export class AppSidebarMenu implements OnInit {



  visible: boolean = false;

  items: MenuItem[] | undefined;

  constructor(
    private layoutService: LayoutService,
  ) {
    effect(() => {
      this.visible = this.layoutService.getSideMenuMobileActiveStatus()
    });
  }


  onCloseMenu() {

  }

  onShowMenu() {

  }

  onVisibleChange($event: boolean) {
    this.layoutService.setSideMenuMobileActive(this.visible);
  }

  ngOnInit() {
    this.items = [
      // {
      //   separator: true
      // },
      {
        label: 'Work Showcase',
        items: [
          {
            label: 'List Of Apps',
            icon: 'pi pi-th-large',
            // shortcut: '⌘+N',
            command(event: MenuItemCommandEvent) {
              console.log('Menu item clicked');
            },
            routerLink:['/showcase']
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


  protected onMenuItemClick(item: any) {
    this.visible = false;
    this.layoutService.setSideMenuMobileActive(false);
  }
}
