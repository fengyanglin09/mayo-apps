import {ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {TableLazyLoadEvent, TableModule} from 'primeng/table';
import {filter, finalize, Subject, switchMap} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {NgForOf, NgStyle} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';
import {createPageRequest, Filter, PageRequest, Sort} from '../../../../shared/models/pageRequest.model';


@UntilDestroy()
@Component({
  selector: 'app-form-view-page',
  imports: [
    NgForOf,
    Skeleton,
    NgStyle,
    TableModule
  ],
  templateUrl: './form-view-page.html',
  styleUrl: './form-view-page.css',
})
export class FormViewPage implements OnInit {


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


  loadFormViewLazy(event?: TableLazyLoadEvent | null) {
    const first = event?.first ?? 0;
    const rows  = event?.rows ?? 15;
    const page  = Math.floor(first / rows);
    const size  = rows;


    const sortField = event?.sortField ?? 'propSubDt'; // pick a default
    const sortOrder = event?.sortOrder === -1 ? 'desc' : 'asc';

    const sorts: Sort[]  = [{ sortBy: sortField as string, sortOrder }]

    // console.log(sorts)

    // this where the default filters is set
    const filters: Filter[] = [
      { field: 'phase', value: 'Waiting for prioritization' },
      { field: 'Type', value: 'RTU' }
    ];

    const pageRequest = createPageRequest({ page, size, filters, sorts });

    // ✅ turn on immediately (no microtask)
    this.loading = true;
    this.cdr.detectChanges(); // ensure mask appears immediately (optional)

    this.formViewService.getPaginatedFormViews(pageRequest)
      .pipe(
        untilDestroyed(this),
        finalize(() => {
          // ✅ hide on next macrotask so PrimeNG overlay repaints reliably
          setTimeout(() => {
            this.loading = false;
            this.cdr.detectChanges();
          }, 0);
        })
      )
      .subscribe(response => {
        this.formView = [...(response.items ?? [])];
        this.totalRecords = response.meta.totalItems ?? 0;

        // ✅ update rows now
        this.cdr.detectChanges();
      });
  }




}
