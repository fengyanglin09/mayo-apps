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
  standalone: true
})
export class AppBreadcrumb implements OnInit {

  constructor(private breadcrumbService: BreadcrumbService) {
  }
  home: MenuItem = { icon: 'fa fa-home', routerLink: '/' };
  breadcrumbItems: MenuItem[] = [];

  ngOnInit(): void {
    this.breadcrumbService.listen(items => {
      this.breadcrumbItems = items.map(item =>{
        /**
         * this is to disable to navigation when clicking on breadcrumb items,
         * as the breadcrumb service is only responsible for displaying the breadcrumb items and not for handling the navigation,
         * which is handled by the routerLink directive in the template.
         * If we keep the routerLink in the breadcrumb items,
         * it will cause navigation to the corresponding route when clicking on the breadcrumb item,
         * which is not the desired behavior. By setting the routerLink to undefined,
         * we can prevent the navigation and allow the breadcrumb service to only display the breadcrumb items without affecting the navigation.
         * */
        item.routerLink = undefined;
        return item;
      });
    });
  }


}
