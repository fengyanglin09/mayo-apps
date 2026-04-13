import {ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, FormsModule, ReactiveFormsModule} from '@angular/forms';
import {DetailedFormPageService} from '../../services/detailed-form-page.service';
import {
  buildFormGroupFromFields,
  GraphUserService,
  LoadingSignal,
  ReactiveFormFieldConfig,
  ReactiveFormSectionConfig,
  setFieldOptions
} from '../../../../shared';
import {ActivatedRoute, Router} from '@angular/router';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {debounceTime, finalize, take, tap} from 'rxjs/operators';
import {Button} from 'primeng/button';
import {Checkbox} from 'primeng/checkbox';
import {DatePicker} from 'primeng/datepicker';
import {InputText} from 'primeng/inputtext';
import {Select} from 'primeng/select';
import {JsonPipe, NgClass} from '@angular/common';
import {catchError, filter, map, of, Subject, switchMap} from 'rxjs';
import {GraphUserDto} from '../../../../shared/models/appUser.model';
import {Textarea} from 'primeng/textarea';
import {TimelineEvent, TimelineLazyEvent} from '../../../../shared/models/timelineEvent.model';
import {VirtualScrollTimeline} from '../../../../shared/ui/virtual-scroll-timeline/virtual-scroll-timeline';


@UntilDestroy()
@Component({
  selector: 'app-form-detail-status-change',
  imports: [
    Button,
    Checkbox,
    DatePicker,
    FormsModule,
    InputText,
    Select,
    ReactiveFormsModule,
    NgClass,
    Textarea,
    JsonPipe,
    VirtualScrollTimeline,
  ],
  templateUrl: './form-detail-status-change.html',
  styleUrl: './form-detail-status-change.css',
  standalone: true
})
export class FormDetailStatusChange implements OnInit {

  trackId: string | null = null;
  type: string | null = null;

  private originalFormValue: any = null;

  form!: FormGroup;
  editMode = false;

  private detailedFormPageService = inject(DetailedFormPageService);

  private graphUserService = inject(GraphUserService);

  private readonly loading = inject(LoadingSignal);

  enterKey$ = new Subject<{field: ReactiveFormFieldConfig; inputValue: string}>();

  enterKeyUserSearchHandler$ = this.enterKey$.pipe(
    debounceTime(50),
    map(values=> {
      return {fieldName: values.field.name, lanId: values.inputValue };
    }),
    filter(({fieldName, lanId}) =>
        lanId !== null
      // && lanId !== ''
    ),
    tap(()=>{this.loading.show()}),
    switchMap(({fieldName, lanId}) =>
      this.graphUserService.getByLanId(lanId).pipe(
        take(1),
        catchError(err => {
          return of(null);
        }),
        map(user => ({fieldName, user} as {fieldName: string; user: GraphUserDto})),
        finalize(() => this.loading.hide()),
      )
    ),
    tap(({fieldName, user}) => {
      if (!this.form) return;
      const prefix = fieldName.replace('LanId', '');

      if (user) {
        this.form.patchValue({
          [`${prefix}Name`]: user.displayName || null,
          [`${prefix}Phone`]: user.preferredPhone || null,
          [`${prefix}Email`]: user.mail || null
        }, { emitEvent: false });
      } else {
        this.form.patchValue({
          [`${prefix}Name`]: null,
          [`${prefix}Phone`]: null,
          [`${prefix}Email`]: null
        }, { emitEvent: false });
      }

    })
  )


  sections: ReactiveFormSectionConfig[] = [
    {key: 'phase-details', label: 'Phase Details'},
    {key: 'licensing-mgr', label: 'Licensing Manager'},
    {key: 'licensing-mgr-sec', label: '2nd Licensing Manager'},
    {key: 'status-note', label: 'Status Note'},
    {key: 'related-searches', label: 'Related Searches'},
  ]

  fields: ReactiveFormFieldConfig[] = [
    {type: 'select', label: 'RTU Phase', name: 'rtuPhaseId', sectionKey: 'phase-details', options:[]},
    {type: 'text', label: 'Other Active Phase', name: 'phaseDesc', sectionKey: 'phase-details'},
    {type: 'calendar', label: 'Final Disposition Date', name: 'finalDispositionDate', sectionKey: 'phase-details'},
    {type: 'calendar', label: 'Licensing Completion Date', name: 'licensingCompletionDate', sectionKey: 'phase-details'},
    {type: 'text', label: 'Licensing Manager (LANID)', trackReturnKey: true, name: 'licensingManagerLanId', sectionKey: 'licensing-mgr'},
    {type: 'text', label: 'Name', name: 'licensingManagerName', readonly: true, sectionKey: 'licensing-mgr'},
    {type: 'text', label: 'Phone', name: 'licensingManagerPhone', readonly: true, sectionKey: 'licensing-mgr'},
    {type: 'text', label: 'Email', name: 'licensingManagerEmail', readonly: true, sectionKey: 'licensing-mgr'},
    {type: 'text', label: '2nd Licensing Manager (LANID)',  trackReturnKey: true, name: 'secondLicensingManagerLanId', sectionKey: 'licensing-mgr-sec'},
    {type: 'text', label: 'Name', name: 'secondLicensingManagerName', readonly: true, sectionKey: 'licensing-mgr-sec'},
    {type: 'text', label: 'Phone', name: 'secondLicensingManagerPhone', readonly: true, sectionKey: 'licensing-mgr-sec'},
    {type: 'text', label: 'Email', name: 'secondLicensingManagerEmail', readonly: true, sectionKey: 'licensing-mgr-sec'},
    {type: 'textarea', label: '', name: 'statusNote', sectionKey: 'status-note'},
    {type: 'textarea', label: '', name: 'relatedSearch', sectionKey: 'related-searches'},
  ]

  groupedFields: Record<string, ReactiveFormFieldConfig[]> = {};


  //-------------------for phase history
  phaseItemSize = 130;
  phaseItemVisibleCount = 6;
  phaseItemTotalCount = 0;
  phaseItems: (TimelineEvent | null)[] = [];
  phaseItemLazyLoading = false;

  showPhaseTimeline= true;


  constructor(
    private fb: FormBuilder,
    private route: ActivatedRoute,
    private router: Router,
    private changeRF: ChangeDetectorRef
  ) {

  }

  ngOnInit(): void {

    this.formInit();

    // data refresh
    this.route.pathFromRoot.forEach(r => {
      r.paramMap.pipe(untilDestroyed(this))
        .subscribe(params => {
          if (params.has('trackId')) {
            this.trackId = params.get('trackId');
            if (this.trackId) {
              this.loadFormData();
              // this.loadPhaseHistoryData(0, this.phaseItemVisibleCount);
            }
          }
          if (params.has('type')) {
            this.type = params.get('type');
          }
          // console.log('trackId:', this.trackId, 'type:', this.type);
        });
    });

    //allow search for users by lanid
    this.enterKeyUserSearchHandler$.pipe(
      untilDestroyed(this),
    ).subscribe();


    //init the virtual scroll



  }

  private formInit() {
    const buildFormResult = buildFormGroupFromFields(this.fields, this.fb);

    this.form = buildFormResult.form;
    this.groupedFields = buildFormResult.groupedFields;

    this.form.disable()
  }

  private loadFormData() {

    this.loading.show();

    this.form.reset({}, {emitEvent: false});

    this.detailedFormPageService.getDetailedFormStatusSectionInfo(this.trackId!)
      .pipe(
        take(1),
        finalize(() => {this.loading.hide();})
      )
      .subscribe(data => {

        //init the rtu form phase options

        setFieldOptions(this.fields, 'rtuPhaseId', data?.rtuPhaseOptions?.map(o => ({value: o.id!, label: o.phaseName!})) ?? []);

        // const {rtuPhase, ...rest} = data;

        this.form.patchValue(data, {emitEvent: false});

        //this.form.patchValue({ rtuPhase: {value: rtuPhase?.id ?? null, label: rtuPhase?.phaseName ?? null}}, { emitEvent: false });

        },
        error => {

        }
      )
  }


  toggleEdit(): void {
    this.editMode = !this.editMode;
    if (this.editMode) {
      this.originalFormValue = structuredClone(this.form.getRawValue())
      this.form.enable({emitEvent: false});
    } else {
      this.form.patchValue(this.originalFormValue);
      this.form.disable({emitEvent: false});
    }
  }

  onSubmit(): void {
    if (this.form.valid) {

      this.loading.show();


      this.detailedFormPageService.updateDetailedFormStatusSectionInfo(this.form.getRawValue(), this.trackId!)
        .pipe(
          take(1),
          finalize(() => this.loading.hide())
        )
        .subscribe(data => {

            this.originalFormValue = structuredClone(data);
            this.toggleEdit();
            this.refreshPhaseTimeline();
          },
          error => {
            this.toggleEdit();
          }
        )

      // this.toggleEdit();
    }
  }


  phaseItemOnLazyLoad(event: TimelineLazyEvent){

    this.loadPhaseHistoryData(event.first!, event.count!);
  }


  private loadPhaseHistoryData(offset: number, limit: number) {

    this.phaseItemLazyLoading = true;

    this.changeRF.markForCheck();

    // const page = Math.floor(offset / limit);
    //
    // const size = limit;

    this.detailedFormPageService.getDetailedFormPhaseHistory(this.trackId!,offset, limit)
      .pipe(take(1),
        finalize(() => {
          this.phaseItemLazyLoading = false;
          this.changeRF.markForCheck();
        })

      )
      .subscribe(data => {
        // console.log(data);

        //   console.log('totalItems =', data.meta?.totalItems);
        //   console.log('items.length =', data.items?.length);
        //   console.log('phaseItems.length before init =', this.phaseItems.length);
        //
        if(!this.phaseItemTotalCount || this.phaseItems.length !== data.meta.totalItemCount){
          this.phaseItemTotalCount = data.meta.totalItemCount;
          this.phaseItems = Array.from({length: data.meta.totalItemCount}, ()=> null);
        }
        //
        //   console.log('phaseItems.length after init =', this.phaseItems.length);
        //
        const updated = [...this.phaseItems];
        //
        const timelineEventDtos = data.rawItems.map(item => ({
          id: item.id,
          title: item.phaseName,
          description: item.phaseDesc,
          eventTime: item.updtTime,
          user: item.updtUser
        } as TimelineEvent) );
        //
        for (let i = 0; i < timelineEventDtos.length; ++i) {
          updated[offset + i] = timelineEventDtos[i];
        }

        this.phaseItems = updated;

        this.changeRF.detectChanges();
      },
      error => {

        this.changeRF.markForCheck();

      }
      )
  }

  private refreshPhaseTimeline(): void {

    this.showPhaseTimeline = false;
    this.phaseItemTotalCount = 0;
    this.phaseItems = [];
    this.phaseItemLazyLoading = false;

    queueMicrotask(() => {
      this.showPhaseTimeline = true;
    })

  }
}
