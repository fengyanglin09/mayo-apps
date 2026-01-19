import { Injectable } from '@angular/core';
import {ActivatedRoute, NavigationEnd, NavigationStart, Router} from '@angular/router';
import {MenuItem} from 'primeng/api';
import {filter} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class BreadcrumbService {
  constructor(private router: Router, private route: ActivatedRoute) {}

  buildBreadcrumb(): MenuItem[] {
    const breadcrumbs: MenuItem[] = [];
    let currentRoute = this.route.root;
    let url = '';

    while (currentRoute.firstChild) {
      currentRoute = currentRoute.firstChild;

      const routeSnapshot = currentRoute.snapshot;

      if (routeSnapshot.url.length > 0) {
        const segment = routeSnapshot.url.map(u => u.path).join('/');
        url += `/${segment}`;

        const label =
          routeSnapshot.data['breadcrumb'] ||
          segment.charAt(0).toUpperCase() + segment.slice(1);

        breadcrumbs.push({
          label,
          routerLink: url
        });
      }
    }

    return breadcrumbs;
  }

  listen(callback: (items: MenuItem[]) => void) {

    // also run once immediately
    callback(this.buildBreadcrumb());

    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd || event instanceof NavigationStart))
      .subscribe(() => {
        callback(this.buildBreadcrumb());
      });


  }
}
