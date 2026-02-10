import { Injectable } from '@angular/core';
import {ActivatedRoute, ActivatedRouteSnapshot, NavigationEnd, NavigationStart, Router} from '@angular/router';
import {MenuItem} from 'primeng/api';
import {filter} from 'rxjs';


type BreadcrumbDef =  {label: string; link: any[] | string; [k: string]: any};
type BreadcrumbsData = BreadcrumbDef | ((params: Record<string, any>) => BreadcrumbDef[])


@Injectable({
  providedIn: 'root',
})
export class BreadcrumbService {
  constructor(private router: Router, private route: ActivatedRoute) {}





  /**
   * Walks down the activated route tree to the deepest active route snapshot
   * and accumulates route params along the way.
   */
  private getDeepestSnapAndParams(): {
    lastSnap: ActivatedRouteSnapshot | null;
    params: Record<string, any>;
  } {
    let current = this.route.root;
    let lastSnap: ActivatedRouteSnapshot | null = null;
    let params: Record<string, any> = {};

    while (current.firstChild) {
      current = current.firstChild;
      lastSnap = current.snapshot;
      params = { ...params, ...lastSnap.params };
    }

    return { lastSnap, params };
  }


  /**
   * Build breadcrumbs deterministically from route data:
   * - The active (deepest) route must provide `data.breadcrumbs`
   * - `data.breadcrumbs` can be either an array or a function(params) => array
   */
  buildBreadcrumb(): MenuItem[] {
    const { lastSnap, params } = this.getDeepestSnapAndParams();
    if (!lastSnap) return [];

    const defs = lastSnap.data?.['breadcrumbs'] as BreadcrumbsData | undefined;
    if (!defs) return [];

    const crumbs = typeof defs === 'function' ? defs(params) : defs;

    return (crumbs ?? []).map((x:BreadcrumbDef) => ({
      label: x.label,
      routerLink: x.link,
    }));
  }


  listen(callback: (items: MenuItem[]) => void) {
    // run once immediately
    callback(this.buildBreadcrumb());

    this.router.events
      .pipe(
        filter(
          (event) =>
            event instanceof NavigationEnd || event instanceof NavigationStart
        )
      )
      .subscribe(() => {
        callback(this.buildBreadcrumb());
      });
  }
}
