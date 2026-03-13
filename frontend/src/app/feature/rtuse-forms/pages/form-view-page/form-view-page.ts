import {AfterViewInit, ChangeDetectorRef, Component, inject, OnInit, ViewChild} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {Table, TableLazyLoadEvent, TableModule} from 'primeng/table';
import {auditTime, combineLatest, distinctUntilChanged, filter, finalize, map, switchMap} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {DatePipe, NgStyle} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';
import {createPageRequest, Filter, Sort} from '../../../../shared/models/pageRequest.model';
import {FormsModule} from '@angular/forms';
import {mergeFilters, toApiFilters, toApiSorts} from '../../../../shared';
import {ActivatedRoute, Router, RouterLink, RouterOutlet} from '@angular/router';
import {isEqual} from 'lodash-es';
import {Button} from 'primeng/button';
import {MessageService} from 'primeng/api';
import {Toast} from 'primeng/toast';
import {ColumnHeader} from '../../../../shared/models/primengTable.model';

type FormViewType = 'prioritization' | 'active' | 'licensing' | 'cleared' | 'taken-off' | 'topbar-search' | 'advanced-search' | null;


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
    RouterOutlet,
    DatePipe
  ],
  templateUrl: './form-view-page.html',
  styleUrl: './form-view-page.css',
  standalone: true
})
export class FormViewPage implements OnInit, AfterViewInit {

  private msgService =  inject(MessageService);

  @ViewChild('dt') table!: Table;

  private suppressNextLazyLoad: boolean = true;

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


    this.loadingDataByParamsChanges();

  }

  ngAfterViewInit(): void {



    this.cdr.detectChanges();
  }


  private loadingDataByParamsChanges() {
    // this.router.events

    combineLatest([
      this.route.params,
      this.route.queryParams,
    ])
     .pipe(

       // coalesce params+query updates into one emission
       auditTime(0), // start with 0; only use 1000 if you truly want a 1s throttle

       // use the emitted values, not snapshot
       map(([params, queryParams]) => ({ params, queryParams })),

       // optional: ignore empty state
       filter(({ params }) => !!params?.['type']),

       // dedupe combined state
       distinctUntilChanged((a, b) => isEqual(a, b)),

       untilDestroyed(this),

    )
      .pipe(
        switchMap(({params, queryParams}) => {
          // Destroy and recreate the table to reset all internal state
          this.tableVisible = false;
          // Clear data immediately to avoid showing stale data
          this.formView = [];
          this.totalRecords = 0;

          this.formViewType = params['type'];

          this.topBarSearchField = queryParams['searchType'];

          // this.clearAllFilters();

          switch (this.formViewType) {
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
            case 'advanced-search': {
              const filteredParams = Object.entries(queryParams)
                .filter(([key, value]) => value !== undefined && value !== null && value !== '');

              console.log(filteredParams);

              this.defaultFilters = [];

              // date conditions
              const submittedDates = filteredParams.filter(([key, value]) => key.startsWith('submittedDt'));

              if (submittedDates.length > 0) {
                const from = submittedDates.find(([key, value]) => key.endsWith('from'))?.[1];
                const to = submittedDates.find(([key, value]) => key.endsWith('to'))?.[1];

                if (from && to) {
                  this.defaultFilters.push({
                    field: 'submittedDt',
                    value: String(from),
                    valueTo: String(to),
                    valueType: "DATES",
                    condition: "BETWEEN"
                  });
                } else if (from) {
                  this.defaultFilters.push({
                    field: 'submittedDt',
                    value: String(from),
                    valueType: "DATES",
                    condition: "ON_OR_AFTER"
                  });
                } else if (to) {
                  this.defaultFilters.push({
                    field: 'submittedDt',
                    value: String(to),
                    valueType: "DATES",
                    condition: "ON_OR_BEFORE"
                  });
                }
              }

              // other conditions
              filteredParams.forEach(([key, value]) => {

                if (key.startsWith('submittedDt')) {
                // already handled above

                } else if (["fdaApproved", "pcrBasedTest", "mlpaBasedTest", "luminexPlatform"].includes(key)) {
                  this.defaultFilters.push({
                    field: key,
                    value: String(value),
                    valueType: "BOOLEAN",
                    condition: "EQUALS"
                  });
                } else {
                  this.defaultFilters.push({
                    field: key,
                    value: String(value),
                    valueType: "TEXT",
                    condition: "CONTAINS"
                  });
                }


              });

              break;
            }
            default: {


              this.defaultFilters = []

              // // unknown type - navigate to a default page
              // this.router.navigate(['/forms/view/prioritization']);
              // return this.loadFormViewObservable(null);
            }
          }

          // // Force change detection to destroy the table
          // this.cdr.detectChanges();

          this.suppressNextLazyLoad = true;
          // Recreate the table
          this.tableVisible = true;
          // this.cdr.detectChanges();

          return this.loadFormViewObservable(null);
        })
      )
      .subscribe(response => {

        this.formView = [...(response.items ?? [])];
        this.totalRecords = response.meta.totalItems ?? 0;
        this.cdr.detectChanges();
        this.suppressNextLazyLoad = false
      },
        error => {
          this.suppressNextLazyLoad = false
        }

      );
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

    if (this.suppressNextLazyLoad){
      return; // ignore the auto-fire caused by table recreation/reset
    }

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
    if (!this.formView || !this.formView.length) {
      this.msgService.add({severity: 'warn', summary: 'No Data', detail: 'No data to export'});
      return;
    }
    // Get visible columns
    const headers = this.cols.map(col => col.header);
    const fields = this.cols.map(col => col.field);
    // Build CSV content
    const csvRows = [headers.join(",")];
    for (const row of this.formView) {
      const values = fields.map(field => {
        let val = (row as any)[field];
        if (val === null || val === undefined) return '';
        // Escape quotes and commas
        val = String(val).replace(/"/g, '""');
        if (val.includes(',') || val.includes('"') || val.includes('\n')) {
          val = '"' + val + '"';
        }
        return val;
      });
      csvRows.push(values.join(","));
    }
    const csvContent = csvRows.join("\r\n");
    // Build descriptive filename
    const now = new Date();
    const pad = (n: number) => n.toString().padStart(2, '0');
    const dateStr = `${now.getFullYear()}-${pad(now.getMonth()+1)}-${pad(now.getDate())}_${pad(now.getHours())}-${pad(now.getMinutes())}`;
    let typeLabel = '';
    switch (this.formViewType) {
      case 'prioritization': typeLabel = 'Pending_Prioritization_List'; break;
      case 'active': typeLabel = 'Active_List'; break;
      case 'licensing': typeLabel = 'Licensing_List'; break;
      case 'cleared': typeLabel = 'Cleared_List'; break;
      case 'taken-off': typeLabel = 'Taken_Off_List'; break;
      case 'topbar-search': typeLabel = 'Topbar_Search_Results'; break;
      default: typeLabel = 'Form_View';
    }
    const filename = `${typeLabel}_${dateStr}.csv`;
    // Download
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    const url = URL.createObjectURL(blob);
    link.setAttribute('href', url);
    link.setAttribute('download', filename);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
    this.msgService.add({severity: 'success', summary: 'Exported', detail: `CSV file '${filename}' downloaded`});
  }
}
