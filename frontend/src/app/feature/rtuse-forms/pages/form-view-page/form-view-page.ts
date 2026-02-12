import {AfterViewInit, ChangeDetectorRef, Component, inject, OnInit, ViewChild} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {Table, TableLazyLoadEvent, TableModule} from 'primeng/table';
import {combineLatest, distinctUntilChanged, finalize, switchMap} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {NgStyle} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';
import {createPageRequest, Filter, Sort} from '../../../../shared/models/pageRequest.model';
import {FormsModule} from '@angular/forms';
import {mergeFilters, toApiFilters, toApiSorts} from '../../../../shared';
import {ActivatedRoute, Router, RouterLink, RouterOutlet} from '@angular/router';
import {isEqual} from 'lodash-es';
import {Button} from 'primeng/button';
import {MessageService} from 'primeng/api';
import {Toast} from 'primeng/toast';

type FormViewType = 'prioritization' | 'active' | 'licensing' | 'cleared' | 'taken-off' | 'topbar-search' | null;


@UntilDestroy()
@Component({
  selector: 'app-form-view-page',
  imports: [
    Skeleton,
    NgStyle,
    TableModule,
    FormsModule,
    RouterLink,
    Button,
    Toast,
    RouterOutlet
  ],
  templateUrl: './form-view-page.html',
  styleUrl: './form-view-page.css',
  standalone: true
})
export class FormViewPage implements OnInit, AfterViewInit {

  private msgService =  inject(MessageService);

  @ViewChild('dt') table!: Table;


  formViewType: FormViewType = null;

  topBarSearchField: string = '';

  tableVisible: boolean = true;

  private formViewService = inject(FormViewService);

  private cdr = inject(ChangeDetectorRef);

  private router = inject(Router);

  private route = inject(ActivatedRoute);

  sortField: string = 'propSubDt'; // default sort column
  sortOrder: number = 1;        // 1 = asc, -1 = desc

  formView: FormViewRow[] = [];

  cols: ColumnHeader[] = [];

  //this needs to be updated based on the page type
  defaultFilters: Filter[] = [
    // { field: 'phase', value: 'Waiting for prioritization' },
    // { field: 'Type', value: 'RTU' }
  ];

  protected totalRecords: number = 0;

  protected loading: boolean = false;

  protected pageSizes: number[] = [10, 15, 25, 50, 100, 1000];

  type: string | null = null;

  ngOnInit(): void {
    this.type = this.route.snapshot.paramMap.get('type');


    this.cols = [
      {id: 1, field: 'trackingNumber', header: 'Tracking #', sortable: false, filterable: true },
      {id: 2, field: 'testName', header: 'Test Name' , sortable: false, filterable: false },
      {id: 3, field: 'liaisonAssigName', header: 'Liaison' , sortable: false, filterable: false },
      {id: 4, field: 'testType', header: 'Test Type' , sortable: false, filterable: false },
      {id: 5, field: 'propSubDt', header: 'Test Pkt Dt' , sortable: true, filterable: false },
      {id: 6, field: 'consultantSiteName', header: 'Site' , sortable: false, filterable: false }
    ];


  }

  ngAfterViewInit(): void {
    combineLatest([
      this.route.params.pipe(distinctUntilChanged(isEqual)),
      this.route.queryParams.pipe(distinctUntilChanged(isEqual)),
    ])
      .pipe(untilDestroyed(this))
      // .pipe(
      //   distinctUntilChanged(([prevParams, prevQuery], [currParams, currQuery]) =>
      //     JSON.stringify(prevParams) === JSON.stringify(currParams) &&
      //     JSON.stringify(prevQuery) === JSON.stringify(currQuery)
      //   )
      // )
      .pipe(
        switchMap(([params, queryParams]) => {
          // Destroy and recreate the table to reset all internal state
          this.tableVisible = false;
          // Clear data immediately to avoid showing stale data
          this.formView = [];
          this.totalRecords = 0;


          this.formViewType = params['type'];

          this.topBarSearchField = queryParams['searchType'];

          // this.clearAllFilters();



          switch(this.formViewType){
            case 'prioritization': {
              this.defaultFilters = [
                {field: 'phase', value: 'Waiting for prioritization', valueType: "TEXT", condition: "CONTAINS"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            case 'active': {
              this.defaultFilters = [
                {field: 'phase', value: 'Active', valueType: "TEXT", condition: "STARTS_WITH"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            case 'licensing': {
              this.defaultFilters = [
                {field: 'phase', value: 'License Review', valueType: "TEXT", condition: "CONTAINS"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            case 'cleared': {
              this.defaultFilters = [
                {field: 'phase', value: 'Cleared', valueType: "TEXT", condition: "CONTAINS"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            case 'taken-off': {
              this.defaultFilters = [
                {field: 'phase', value: 'Taken off List', valueType: "TEXT", condition: "CONTAINS"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            case 'topbar-search': {
              // no default filters

              const field = queryParams['searchType'];
              const value = queryParams['searchTerm'];

              this.defaultFilters = [
                {field: field, value: value, valueType: "TEXT", condition: "CONTAINS"},
                {field: 'Type', value: 'RTU', valueType: "TEXT", condition: "EQUALS"}
              ];
              break;
            }
            default: {

              this.defaultFilters = []

              // // unknown type - navigate to a default page
              // this.router.navigate(['/forms/view/prioritization']);
              // return this.loadFormViewObservable(null);
            }
          }

          // Force change detection to destroy the table
          this.cdr.detectChanges();

          // Recreate the table
          this.tableVisible = true;
          this.cdr.detectChanges();

          return this.loadFormViewObservable(null);
        })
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

    this.cdr.detectChanges();
  }


  loadFormViewObservable(event?: TableLazyLoadEvent | null) {
    // this.table.clear();


    const first = event?.first ?? 0;
    const rows  = event?.rows ?? 15;
    const page  = Math.floor(first / rows);
    const size  = rows;

    // default sort
    const defaultSort: Sort = {
      sortBy: 'propSubDt',
      sortOrder: 'DESC'
    };

    const sorts = toApiSorts(event, defaultSort);

    const userFilters = toApiFilters(event);


    const filters = mergeFilters(this.defaultFilters, userFilters);

    const pageRequest = createPageRequest({ page, size, filters, sorts });

    this.loading = true;

    return this.formViewService.getPaginatedFormViews(pageRequest)
      .pipe(
        untilDestroyed(this),
        finalize(() => setTimeout(() => {
          this.loading = false;
          this.cdr.detectChanges();
        },1))
      )

  }

  loadFormViewLazy(event?: TableLazyLoadEvent | null){
    this.loadFormViewObservable(event)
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


  protected exportToCSV() {
    //todo swaroop implement it
    this.msgService.add({severity: 'info', summary: 'Info', detail: 'export to CSV clicked'});
  }
}
