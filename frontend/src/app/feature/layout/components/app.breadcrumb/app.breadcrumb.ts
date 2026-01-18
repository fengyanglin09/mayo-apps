import {Component, OnInit} from '@angular/core';
import {MenuItem} from 'primeng/api';
import {Breadcrumb} from 'primeng/breadcrumb';
import {BreadcrumbService} from '../../services/breadcrumb.service';

@Component({
  selector: '[app-breadcrumb]',
  imports: [
    Breadcrumb
  ],
  templateUrl: './app.breadcrumb.html',
  styleUrl: './app.breadcrumb.scss',
})
export class AppBreadcrumb implements OnInit {

  constructor(private breadcrumbService: BreadcrumbService) {
  }
  home: MenuItem = { icon: 'fa fa-home', routerLink: '/' };
  breadcrumbItems: MenuItem[] = [];

  ngOnInit(): void {
    this.breadcrumbService.listen(items => {
      this.breadcrumbItems = items;
    });
  }


}
