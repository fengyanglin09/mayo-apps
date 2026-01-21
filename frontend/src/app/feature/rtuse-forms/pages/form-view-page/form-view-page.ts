import {AfterViewInit, ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {TableLazyLoadEvent, TableModule} from 'primeng/table';
import {filter, finalize, Subject, switchMap, combineLatest} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {NgForOf, NgStyle} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';
import {createPageRequest, Filter, PageRequest, Sort} from '../../../../shared/models/pageRequest.model';
import {FormsModule} from '@angular/forms';
import {InputText} from 'primeng/inputtext';
import {mergeFilters, toApiFilters, toApiSorts} from '../../../../shared';
import {ActivatedRoute, Router} from '@angular/router';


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

  formViewType: string = "";

  private formViewService = inject(FormViewService);

  private cdr = inject(ChangeDetectorRef);

  private router = inject(Router);

  private route = inject(ActivatedRoute);

  sortField: string = 'propSubDt'; // default sort column
  sortOrder: number = 1;        // 1 = asc, -1 = desc

  formView: FormViewRow[] = [];

  cols: ColumnHeader[] = [];


  protected totalRecords: number = 0;

  protected loading: boolean = false;

  ngOnInit(): void {

    combineLatest([
      this.route.params,
      this.route.queryParams
    ]).subscribe(([params, queryParams]) => {
      this.formViewType = params['type'];
      const value = queryParams['paramName'];
    })



    this.route.params.subscribe(params => {
      this.formViewType = params['type'];
    });

    this.route.queryParams.subscribe(params => {
      const value = params['paramName'];
    });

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


    // default sort
    const defaultSort: Sort = {
      sortBy: 'propSubDt',
      sortOrder: 'desc'
    };

    const sorts = toApiSorts(event, defaultSort);

    const defaultFilters: Filter[] = [
      { field: 'phase', value: 'Waiting for prioritization' },
      { field: 'Type', value: 'RTU' }
    ];

    const userFilters = toApiFilters(event);


    // console.log(userFilters);

    const filters = mergeFilters(defaultFilters, userFilters);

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








}
