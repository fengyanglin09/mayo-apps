import {AfterViewInit, ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {TableLazyLoadEvent, TableModule} from 'primeng/table';
import {filter, finalize, Subject, switchMap} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {NgForOf, NgStyle} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';
import {createPageRequest, Filter, PageRequest, Sort} from '../../../../shared/models/pageRequest.model';
import {FormsModule} from '@angular/forms';
import {InputText} from 'primeng/inputtext';


@UntilDestroy()
@Component({
  selector: 'app-form-view-page',
  imports: [
    NgForOf,
    Skeleton,
    NgStyle,
    TableModule,
    FormsModule,
    InputText
  ],
  templateUrl: './form-view-page.html',
  styleUrl: './form-view-page.css',
})
export class FormViewPage implements OnInit, AfterViewInit {



  private formViewService = inject(FormViewService);

  private cdr = inject(ChangeDetectorRef);

  sortField: string = 'propSubDt'; // default sort column
  sortOrder: number = 1;        // 1 = asc, -1 = desc

  formView: FormViewRow[] = [];

  cols: ColumnHeader[] = [];


  protected totalRecords: number = 0;

  protected loading: boolean = false;

  ngOnInit(): void {

    this.cols = [
      { field: 'trackingNumber', header: 'Tracking #', sortable: false, filterable: true },
      { field: 'testName', header: 'Test Name' , sortable: false, filterable: false },
      { field: 'liaisonAssigName', header: 'Liaison' , sortable: false, filterable: false },
      { field: 'testType', header: 'Test Type' , sortable: false, filterable: false },
      { field: 'propSubDt', header: 'Test Pkt Dt' , sortable: true, filterable: false },
      { field: 'consultantSiteName', header: 'Site' , sortable: false, filterable: false }
    ];


    this.loadFormViewLazy(null);
  }

  ngAfterViewInit(): void {
    this.cdr.detectChanges();
  }


  loadFormViewLazy(event?: TableLazyLoadEvent | null) {
    const first = event?.first ?? 0;
    const rows  = event?.rows ?? 15;
    const page  = Math.floor(first / rows);
    const size  = rows;

    const sorts = this.toApiSorts(event);

    const defaultFilters: Filter[] = [
      { field: 'phase', value: 'Waiting for prioritization' },
      { field: 'Type', value: 'RTU' }
    ];

    const userFilters = this.toApiFilters(event);


    // console.log(userFilters);

    const filters = this.mergeFilters(defaultFilters, userFilters);

    const pageRequest = createPageRequest({ page, size, filters, sorts });

    this.loading = true;

    this.formViewService.getPaginatedFormViews(pageRequest)
      .pipe(
        untilDestroyed(this),
        finalize(() => setTimeout(() => {
          this.loading = false;
          this.cdr.detectChanges();
        },1))
      )
      .subscribe(response => {
        // 1) Clear quickly (forces PrimeNG to rebuild rows)
        // 2) Next microtask: apply real data
        // queueMicrotask(() => {
          this.formView = [...(response.items ?? [])];
          this.totalRecords = response.meta.totalItems ?? 0;
          this.cdr.detectChanges();
        // });
      });
  }



  private mergeFilters(defaults: Filter[], user: Filter[]): Filter[] {
    const map = new Map<string, Filter>();

    for (const f of defaults) map.set(f.field, f);
    for (const f of user) map.set(f.field, f); // user overrides

    return Array.from(map.values());
  }


  private toApiFilters(event?: TableLazyLoadEvent | null): Filter[] {
    const out: Filter[] = [];

    console.log('event.filters:', event?.filters);

    const f = event?.filters;
    if (!f) return out;

    for (const [field, meta] of Object.entries(f)) {
      if (!meta) continue;

      // meta can be a single object or an array (depending on filter mode)
      const metas = Array.isArray(meta) ? meta : [meta];

      for (const m of metas) {
        const value = (m as any)?.value;

        // ignore empty values (null/undefined/empty string)
        if (value === null || value === undefined) continue;
        if (typeof value === 'string' && value.trim() === '') continue;

        out.push({ field, value: String(value) });
      }
    }

    return out;
  }


  private toApiSorts(event?: TableLazyLoadEvent | null): Sort[] {
    // default sort
    const defaultSort: Sort = {
      sortBy: 'propSubDt',
      sortOrder: 'desc'
    };

    if (!event) {
      return [defaultSort];
    }

    // Multi-sort support (future-proof)
    if (event.multiSortMeta?.length) {
      return event.multiSortMeta.map(m => ({
        sortBy: m.field,
        sortOrder: m.order === -1 ? 'desc' : 'asc'
      }));
    }

    // Single sort
    if (event.sortField) {
      return [{
        sortBy: event.sortField as string,
        sortOrder: event.sortOrder === -1 ? 'desc' : 'asc'
      }];
    }

    return [defaultSort];
  }




}
