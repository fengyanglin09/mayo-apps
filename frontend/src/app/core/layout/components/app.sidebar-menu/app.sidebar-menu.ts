import {Component, effect, OnInit} from '@angular/core';
import {Drawer} from 'primeng/drawer';
import {LayoutService} from '../../services/layout.service';
import {MenuItem, MenuItemCommandEvent, PrimeTemplate} from 'primeng/api';
import {Menu} from 'primeng/menu';
import {Badge} from 'primeng/badge';
import {Ripple} from 'primeng/ripple';
import {RouterLink} from '@angular/router';
import {SideMenuService} from '../../../services/side-menu.service';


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
    private sideMenuService: SideMenuService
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
    this.items = this.sideMenuService.items;
  }


  protected onMenuItemClick(item: any) {
    this.visible = false;
    this.layoutService.setSideMenuMobileActive(false);
  }
}
