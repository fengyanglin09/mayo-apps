import {ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import {FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {JsonPipe, NgClass} from '@angular/common';
import {Button, ButtonDirective} from 'primeng/button';
import {InputText} from 'primeng/inputtext';
import {CheckboxModule} from 'primeng/checkbox';
import {Select} from 'primeng/select';
import {DatePicker} from 'primeng/datepicker';
import {
  addArrayItem,
  buildFormGroupFromFields,
  getFormArray,
  GraphUserService,
  LoadingSignal, ReactiveFormFieldConfig, removeArrayItem, setFieldOptions,
} from '../../../../shared';
import {DetailedFormPageService} from '../../services/detailed-form-page.service';
import {debounceTime, finalize, take, tap} from 'rxjs/operators';
import {ActivatedRoute, Router} from '@angular/router';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';
import {RtuDetailPageHeaderSectionDto} from '../../services/detailed-form-page-models/rut-detail-page-header-section.model';
import {LabDivisionSiteService} from '../../../generals/services/lab-division-site.service';
import {catchError, distinctUntilChanged, filter, map, of, Subject, switchMap} from 'rxjs';
import {GraphUserDto} from '../../../../shared/models/appUser.model';


@UntilDestroy()
@Component({
  selector: 'app-form-detail-header-section',
  standalone: true,
  templateUrl: './form-detail-header-section.html',
  styleUrl: './form-detail-header-section.css',
  imports: [
    JsonPipe,
    ReactiveFormsModule,
    ButtonDirective,
    InputText,
    CheckboxModule,
    Select,
    DatePicker,
    NgClass,
    Button
  ]
})
export class FormDetailHeaderSection implements OnInit {

  trackId: string | null = null;
  type: string | null = null;

  private originalFormValue: any = null;

  form!: FormGroup;
  editMode = false;

  private detailedFormPageService = inject(DetailedFormPageService);

  private graphUserService = inject(GraphUserService);

  private labDivisionSiteService = inject(LabDivisionSiteService);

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

  sections = [
    { key: 'submission-info', label: 'Submission Info' },
    { key: 'primary-consultant', label: 'Primary Consultant' },
    { key: 'additional-contact', label: 'Additional Contact' },
    { key: 'liaison-assigned', label: 'Liaison Assigned' },
    { key: 'merged-form', label: 'Merged Forms' },
  ];

  fields: ReactiveFormFieldConfig[] = [
    //submission info section
    { type: 'text', label: 'Test Name', name: 'submissionInfoTestName', required: false, sectionKey: 'submission-info' },

    { type: 'calendar', label: 'Submitted Date', name: 'submissionInfoSubmittedDate', sectionKey: 'submission-info' },

    { type: 'calendar', label: 'Proposed Completion Date', name: 'submissionInfoCompletionDate', sectionKey: 'submission-info' },

    //primary consultant
    { type: 'text', label: 'Lan ID', name: 'primaryConsultantLanId', trackReturnKey: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Name', name: 'primaryConsultantName', readonly: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Phone', name: 'primaryConsultantPhone', readonly: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Email', name: 'primaryConsultantEmail', readonly: true, sectionKey: 'primary-consultant' },
    {
      type: 'select',
      label: 'Site',
      name: 'primaryConsultantSiteId',
      sectionKey: 'primary-consultant',
      options:[]

    },
    {
      type: 'select',
      label: 'Division',
      name: 'primaryConsultantDivisionId',
      sectionKey: 'primary-consultant',
      options: []

    },
    {
      type: 'select',
      label: 'Laboratory',
      name: 'primaryConsultantLaboratoryId',
      sectionKey: 'primary-consultant',
      options: []

    },



    // additional contact

    { type: 'text', label: 'Lan ID', name: 'additionalContactLanId',  trackReturnKey: true, sectionKey: 'additional-contact' },
    {
      type: 'select',
      label: 'Job Title',
      name: 'additionalContactJobTitle',
      sectionKey: 'additional-contact',
      options: [
        { label: 'Assistant Supervisor', value: 'Assistant Supervisor' },
        { label: 'Development Tech', value: 'Development Tech' },
        { label: 'Quality Specialist', value: 'Quality Specialist' },
        { label: 'Supervisor', value: 'Supervisor' },
        { label: 'Technical Specialist', value: 'Technical Specialist' },
        { label: 'Other', value: 'Other' },
      ]
    },
    { type: 'text', label: 'Name', name: 'additionalContactName', readonly: true, sectionKey: 'additional-contact' },
    { type: 'text', label: 'Phone', name: 'additionalContactPhone', readonly: true, sectionKey: 'additional-contact' },
    { type: 'text', label: 'Email', name: 'additionalContactEmail', readonly: true, sectionKey: 'additional-contact' },

    // Liaison Assigned

    { type: 'text', label: 'Lan ID', name: 'liaisonAssignedLanId',  trackReturnKey: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Name', name: 'liaisonAssignedName',  readonly: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Phone', name: 'liaisonAssignedPhone', readonly: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Email', name: 'liaisonAssignedEmail', readonly: true, sectionKey: 'liaison-assigned' },


    {
      type: 'array',
      label: 'rtu tracking#',
      name: 'mergedRtuFormList',
      sectionKey: 'merged-form',
      controls: [
        { type: 'text', label: 'RTU Track#', name: 'rtuTrackNumber' }
      ]
    }
  ];



  groupedFields: Record<string, ReactiveFormFieldConfig[]> = {};

  constructor(protected fb: FormBuilder,
              private route: ActivatedRoute,
              private router: Router,
              private changeRF: ChangeDetectorRef
  ) {

  }

  ngOnInit(): void {
    this.pageInit();

    this.enterKeyUserSearchHandler$.pipe(
      untilDestroyed(this),
    ).subscribe();

    // data refresh
    this.route.pathFromRoot.forEach(r => {
      r.paramMap.pipe(untilDestroyed(this))
        .subscribe(params => {
        if (params.has('trackId')) {
          this.trackId = params.get('trackId');
          if (this.trackId) {
            this.loadFormData();
          }
        }
        if (params.has('type')) {
          this.type = params.get('type');
        }
      });
    });

  }

  private pageInit() {
    this.loadPrimaryConsultantSiteOptions();

    this.formInit();

    this.setupPrimaryConsultantCascadingSelects();
  }



  private loadFormData() {

    this.loading.show();

    this.form.reset({}, {emitEvent: false});

    this.detailedFormPageService.getDetailedFormHeaderSectionInfo(this.trackId!)
      .pipe(
        take(1),
        finalize(() => {this.loading.hide();})
      )
      .subscribe(data => {
          this.initFormData(data);
        },
        error => {

        }
      )
  }

  private initFormData(patchData: RtuDetailPageHeaderSectionDto) {

    const {
      primaryConsultantSiteId,
      primaryConsultantDivisionId,
      primaryConsultantLaboratoryId,
      ...nonSelectFieldsData
    } = patchData;

    this.patchNonSelectFields(nonSelectFieldsData as RtuDetailPageHeaderSectionDto);

    //this.patchPrimaryConsultantSelectFields(primaryConsultantSiteId, primaryConsultantDivisionId, primaryConsultantLaboratoryId);

    /**
     * note: this will trigger value change event
     * for all select change observables
     * */
    this.form.patchValue({primaryConsultantSiteId,
      primaryConsultantDivisionId,
      primaryConsultantLaboratoryId})

  }


  private patchNonSelectFields(patchData: RtuDetailPageHeaderSectionDto): void {
    if (Array.isArray(patchData.mergedRtuFormList)) {
      const mergedArray = getFormArray(this.form,'mergedRtuFormList')!;

      while (mergedArray.length > 0) {
        mergedArray.removeAt(0);
      }

      patchData.mergedRtuFormList.forEach((item: any) => {
        mergedArray.push(this.fb.group({
          rtuTrackNumber: [item.rtuTrackNumber || null]
        }));
      });
    }

    this.form.patchValue(patchData, { emitEvent: false });
  }

  /**
   * this is to create reactive form
   * */
  private formInit() {

    const buildFormResult = buildFormGroupFromFields(this.fields, this.fb);

    this.form = buildFormResult.form;
    this.groupedFields = buildFormResult.groupedFields;

    this.form.disable()
  }



  private loadPrimaryConsultantSiteOptions(): void {
      this.labDivisionSiteService.getSites()
      .pipe(take(1))
      .subscribe(sites => {
        setFieldOptions(this.fields,'primaryConsultantSiteId', sites.map(s => ({ label: s.name!, value: s.id })));
      },
        error => {
        setFieldOptions(this.fields,'primaryConsultantSiteId', []);
        }
      )
  }



  private setupPrimaryConsultantCascadingSelects(): void {
    const siteControl = this.form.get('primaryConsultantSiteId');
    const divisionControl = this.form.get('primaryConsultantDivisionId');
    const laboratoryControl = this.form.get('primaryConsultantLaboratoryId');


    siteControl?.valueChanges
      .pipe(
        untilDestroyed(this),
        distinctUntilChanged(),
        tap((siteId)=>{
          // immediately clear dependent controls/options so UI resets fast
          divisionControl?.reset(null, {emitEvent: false});
          laboratoryControl?.reset(null, {emitEvent: false});
          setFieldOptions(this.fields,'primaryConsultantDivisionId',[]);
          setFieldOptions(this.fields,'primaryConsultantLaboratoryId',[]);
        }),
        // igore null/undefined (no site selected)
        filter((siteId: number | null)=> siteId !=null),
        // cancel previous in-flight request when a new siteId arrives
        switchMap((siteId: number)=>
          this.labDivisionSiteService.getDivisionsBySite(siteId).pipe(
            // on error return empty array so the outer stream continues
            catchError(err => {
              console.error('Failed to load load divisions for site', siteId, err);
              return of([]);
            }),
            finalize(() => this.changeRF.detectChanges())
          )
        )
      ).subscribe(
      (divisions)=>{
        setFieldOptions(this.fields,'primaryConsultantDivisionId',divisions.map(d => ({ label: d.name!, value: d.id })));
      }
    );



    divisionControl?.valueChanges
      .pipe(
        untilDestroyed(this),
        distinctUntilChanged(),
        tap(()=>{
          laboratoryControl?.reset(null, {emitEvent: false});
          setFieldOptions(this.fields,'primaryConsultantLaboratoryId',[]);
        }),
        filter((divisionId: number | null) => divisionId !=null),
        switchMap((divisionId: number) =>
          this.labDivisionSiteService.getLaboratoriesByDivision(divisionId).pipe(
            catchError(err => {
              console.error('Failed to load load laboratories for division', divisionId, err);
              return of([]);
            }),
            finalize(() => this.changeRF.detectChanges())
          )
        )
      )
      .subscribe((labs) => {
        setFieldOptions(this.fields, 'primaryConsultantLaboratoryId', labs.map(lab => ({ label: lab.name!, value: lab.id })));
      })

  }




  toggleEdit(): void {
    this.editMode = !this.editMode;
    if (this.editMode) {
      this.originalFormValue = structuredClone(this.form.getRawValue())
      this.form.enable({emitEvent: false});
    } else {
      this.initFormData(this.originalFormValue);
      this.form.disable({emitEvent: false});
    }
  }

  onSubmit(): void {
    if (this.form.valid) {

      this.loading.show();

      this.detailedFormPageService.updateDetailedFormHeaderSectionInfo(this.form.getRawValue(), this.trackId!)
      .pipe(
        take(1),
        finalize(() => this.loading.hide())
      )
      .subscribe(data => {

          this.originalFormValue = structuredClone(data);
          this.toggleEdit();
        },
          error => {
            this.toggleEdit();
        }
      )

      // this.toggleEdit();
    }
  }

  protected goToRtuDetailPage(value: string) {
    this.router.navigate(['forms', 'topbar-search', 'forms-detail', value]);
  }


  protected readonly addArrayItem = addArrayItem;
  protected readonly getFormArray = getFormArray;
  protected readonly removeArrayItem = removeArrayItem;

}
