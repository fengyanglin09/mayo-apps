import {ChangeDetectorRef, Component, effect, inject, OnInit} from '@angular/core';
import {Button} from 'primeng/button';
import {ActivatedRoute, Router, RouterOutlet} from '@angular/router';
import {ResponseLetterRow} from '../../services/response-letter.model';
import {createPageRequest, Filter, Sort} from '../../../../shared/models/pageRequest.model';
import {TableLazyLoadEvent, TableModule} from 'primeng/table';
import {ResponseLetterService} from '../../services/response-letter.service';
import {mergeFilters, toApiFilters, toApiSorts} from '../../../../shared';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {finalize} from 'rxjs';
import {Skeleton} from 'primeng/skeleton';
import {DatePipe, NgStyle} from '@angular/common';
import {SplitButton} from 'primeng/splitbutton';
import {MessageService} from 'primeng/api';
import {DialogRouteRefreshService} from '../../../../shared/ui/dialog-route/services/dialog-route-refresh-service';
import {booleanFilterOptions, ColumnHeader} from '../../../../shared/models/primengTable.model';
import {Select} from 'primeng/select';
import {FormsModule} from '@angular/forms';


@UntilDestroy()
@Component({
  selector: 'app-letter-template',
  imports: [
    Button,
    RouterOutlet,
    TableModule,
    Skeleton,
    NgStyle,
    DatePipe,
    SplitButton,
    Select,
    FormsModule
  ],
  templateUrl: './letter-template.html',
  styleUrl: './letter-template.css',
  standalone: true
})
export class LetterTemplate implements OnInit {

  private router = inject(Router);
  private activeRoute = inject(ActivatedRoute);
  private responseLetterService = inject(ResponseLetterService);
  private cdr = inject(ChangeDetectorRef);
  private pageRefreshService = inject(DialogRouteRefreshService);
  private messageService = inject(MessageService);


  private lastLazyLoadEvent: TableLazyLoadEvent | null = null;

  cols: ColumnHeader[] = [];

  //these are for primeng table lazy loading and pagination
  protected sortField = 'updt_time'; // default sort field
  protected sortOrder = -1; // 1 = asc, -1 = desc

  defaultFilters: Filter[] = [
    // { field: 'phase', value: 'Waiting for prioritization' },
    // { field: 'Type', value: 'RTU' }
  ];

  protected responseLetters: ResponseLetterRow[] = [];

  protected totalRecords: number = 0;

  protected loading = false;

  protected pageSizes: number[] = [10, 15, 25, 50, 100];

  private pageRefreshTriggerKey: string = 'response-letter-template'
  private pageRefresh = this.pageRefreshService.signal(this.pageRefreshTriggerKey);
  private refreshEffect = effect(() => {
    const version = this.pageRefresh();

    if (version > 0) {
      this.loadResponseLettersLazy(this.lastLazyLoadEvent);
    }
  });

  constructor() {
    // //effect needed to be put in a place having injection context
    // effect(() => {
    //   const version = this.pageRefresh();
    //
    //   if (version > 0) {
    //     this.loadResponseLettersLazy(this.lastLazyLoadEvent)
    //   }
    //
    // });
  }

  ngOnInit(): void {
    this.cols = [
      {id: 0, field: 'actions', header: 'Actions', sortable: false, filterable: false},
      {id: 1, field: 'name', header: 'Name', sortable: false, filterable: false},
      // {id: 2, field: 'updtUser', header: 'Updated By', sortable: false, filterable: false},
      {id: 3, field: 'updtTime', header: 'Updated On', sortable: false, filterable: false},
      {id: 4, field: 'active', header: 'Is Active', sortable: false, filterable: true, filterType: "boolean"},
    ]




  }


  protected loadResponseLettersLazy(event?: TableLazyLoadEvent | null) {

    this.lastLazyLoadEvent = event ?? this.lastLazyLoadEvent;

    this.loadResponseLettersObservable(event).subscribe(response => {
      this.responseLetters = (response.items ?? []).map(row => ({
        ...row,
        actions: [
          {
            label: 'Edit',
            command: () => this.editResponseLetter(row)
          },
          {
            label: 'Deactivate',
            command: () => this.deactivateResponseLetter(row)
          },
          {
            label: 'Activate',
            command: () => this.activateResponseLetter(row)
          }
        ]
      }));

      this.totalRecords = response.meta.totalItems ?? 0;
      this.cdr.detectChanges();
    });
  }

  private loadResponseLettersObservable(event: TableLazyLoadEvent | null | undefined) {
      const first = event?.first ?? 0;
      const rows = event?.rows ?? 15;
      const page = Math.floor((first / rows));
      const size = rows


      // default sort
      const additionalSort: Sort = {
        sortBy: 'active',
        sortOrder: 'DESC'
      }

    const sorts = toApiSorts(event);

    sorts.unshift(additionalSort);

    const userFilters = toApiFilters(event);
    const filters = mergeFilters(this.defaultFilters, userFilters);

    const pageRequest = createPageRequest({ page, size, filters, sorts });

    this.loading = true;

    return this.responseLetterService.getPaginatedResponseLetters(pageRequest)
      .pipe(
        untilDestroyed(this),
        finalize(()=>{
          setTimeout(() => {
            this.loading = false;
            this.cdr.detectChanges();
          }, 10)
        })
      )

  }


  protected createNewTemplate($event: MouseEvent) {
    this.router.navigate(['template', 'create', '-1'], {relativeTo: this.activeRoute});
  }


  private editResponseLetter(rowData: ResponseLetterRow) {
    // Use rowData as needed
    this.router.navigate(['template', 'edit', rowData.id],
      {
        relativeTo: this.activeRoute,
      });
  }

  private deactivateResponseLetter(rowData: ResponseLetterRow) {
    // Use rowData as needed
    // Implement retire logic here

    this.responseLetterService.deactivate(rowData.id!)
      .subscribe(response => {
        this.pageRefreshService.trigger(this.pageRefreshTriggerKey);
      },
        error => {
          this.messageService.add({ severity: 'error', summary: 'Error', detail: 'change failed' });
        }

      )
  }

  private activateResponseLetter(rowData: ResponseLetterRow) {
    // Use rowData as needed
    // Implement retire logic here
    this.responseLetterService.activate(rowData.id!)
      .subscribe(response => {
        this.pageRefreshService.trigger(this.pageRefreshTriggerKey);
      },
        error => {
          this.messageService.add({ severity: 'error', summary: 'Error', detail: 'change failed' });
        }

      )
  }

  protected readonly booleanFilterOptions = booleanFilterOptions;
}

