import {Component, inject, OnInit} from '@angular/core';
import {FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {JsonPipe, NgClass} from '@angular/common';
import {Button, ButtonDirective} from 'primeng/button';
import {InputText} from 'primeng/inputtext';
import {CheckboxModule} from 'primeng/checkbox';
import {Select} from 'primeng/select';
import {DatePicker} from 'primeng/datepicker';
import {ReactiveFormFieldConfig} from '../../../../shared';
import {DetailedFormPageService} from '../../services/detailed-form-page.service';
import {take} from 'rxjs';
import {ActivatedRoute, Router} from '@angular/router';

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

  form!: FormGroup;
  editMode = false;

  private detailedFormPageService = inject(DetailedFormPageService);

  sections = [
    { key: 'submission-info', label: 'Submission Info' },
    { key: 'primary-consultant', label: 'Primary Consultant' },
    { key: 'additional-contact', label: 'Additional Contact' },
    { key: 'liaison-assigned', label: 'Liaison Assigned' },
    { key: 'merged-form', label: 'Merged Forms' },
  ];

  fields: ReactiveFormFieldConfig[] = [
    //submission info section
    { type: 'text', label: 'Test Name', name: 'submissionInfoTestName', required: true, sectionKey: 'submission-info' },

    { type: 'calendar', label: 'Submitted Date', name: 'submissionInfoSubmittedDate', sectionKey: 'submission-info' },

    { type: 'calendar', label: 'Proposed Completion Date', name: 'submissionInfoCompletionDate', sectionKey: 'submission-info' },

    //primary consultant
    { type: 'text', label: 'Lan ID', name: 'primaryConsultantLanId', required: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Name', name: 'primaryConsultantName', readonly: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Phone', name: 'primaryConsultantPhone', readonly: true, sectionKey: 'primary-consultant' },
    { type: 'text', label: 'Email', name: 'primaryConsultantEmail', readonly: true, sectionKey: 'primary-consultant' },
    {
      type: 'select',
      label: 'Site',
      name: 'primaryConsultantSite',
      sectionKey: 'primary-consultant',
      options: [
        { label: 'Rochester', value: 'rochester' },
        { label: 'Florida', value: 'florida' },
        { label: 'Arizona', value: 'arizona' },
        { label: 'Other', value: 'other' }
      ]
    },
    {
      type: 'select',
      label: 'Division',
      name: 'primaryConsultantDivision',
      sectionKey: 'primary-consultant',
      options: [
        { label: 'Anatomic Pathology', value: 'Anatomic Pathology' },
        { label: 'Clinical Biochemistry and Immunology', value: 'Clinical Biochemistry and Immunology' },
        { label: 'Clinical Core Laboratory Services', value: 'Clinical Core Laboratory Services' },
        { label: 'Clinical Microbiology', value: 'Clinical Microbiology' },
        { label: 'Experimental Pathology', value: 'Experimental Pathology' },
        { label: 'Hematopathology', value: 'Hematopathology' },
        { label: 'Laboratory Genetics', value: 'Laboratory Genetics' },
        { label: 'Non-DLMP', value: 'Non-DLMP' },
        { label: 'Non-Rochester Sites', value: 'Non-Rochester Sites' },
        { label: 'Transfusion Medicine', value: 'Transfusion Medicine' },
      ]
    },
    {
      type: 'select',
      label: 'Laboratory',
      name: 'primaryConsultantLaboratory',
      sectionKey: 'primary-consultant',
      options: [
        { label: 'Cell Kinetics', value: 'Cell Kinetics' },
        { label: 'DNA Coagulation (inactive)', value: 'DNA Coagulation (inactive)' },
        { label: 'Hematopathology Morphology', value: 'Hematopathology Morphology' },
        { label: 'Metabolic Hematology', value: 'Metabolic Hematology' },
        { label: 'Molecular Hematopathology', value: 'Molecular Hematopathology' },
        { label: 'Special Coagulation', value: 'Special Coagulation' },
        { label: 'Special Coagulation DNA Diagnostic', value: 'Special Coagulation DNA Diagnostic' },
      ]
    },

    // additional contact

    { type: 'text', label: 'Lan ID', name: 'additionalContactLanId', required: true, sectionKey: 'additional-contact' },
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

    { type: 'text', label: 'Lan ID', name: 'liaisonAssignedLanId', required: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Name', name: 'liaisonAssignedName',  readonly: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Phone', name: 'liaisonAssignedPhone', readonly: true, sectionKey: 'liaison-assigned' },
    { type: 'text', label: 'Email', name: 'liaisonAssignedEmail', readonly: true, sectionKey: 'liaison-assigned' },

    // {
    //   type: 'select',
    //   label: 'Site',
    //   name: 'site',
    //   sectionKey: 'primary-consultant',
    //   options: [
    //     { label: 'Rochester', value: 'rochester' },
    //     { label: 'Florida', value: 'florida' },
    //     { label: 'Arizona', value: 'arizona' },
    //     { label: 'Other', value: 'other' }
    //   ]
    // },
    //
    // { type: 'number', label: 'Age', name: 'age', sectionKey: 'primary-consultant' },
    // {
    //   type: 'select',
    //   label: 'Status',
    //   name: 'status',
    //   sectionKey: 'primary-consultant',
    //   options: [
    //     { label: 'Active', value: 'active' },
    //     { label: 'Inactive', value: 'inactive' }
    //   ]
    // },
    // { type: 'calendar', label: 'Date of Birth', name: 'dob', sectionKey: 'liaison-assigned' },
    // { type: 'checkbox', label: 'Subscribe', name: 'subscribe', sectionKey: 'regulatory-user' },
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

  constructor(private fb: FormBuilder,private route: ActivatedRoute, private router: Router) {

  }

  ngOnInit(): void {
    this.formInit();


    // Walk up the route tree to find both params
    this.route.pathFromRoot.forEach(r => {
      r.paramMap.subscribe(params => {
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

    // // Subscribe to route param changes and reload data when trackId changes
    // this.route.paramMap.subscribe(params => {
    //   const newTrackId = params.get('trackId');
    //   if (newTrackId && newTrackId !== this.trackId) {
    //     this.trackId = newTrackId;
    //     this.loadFormData();
    //   }
    // });
    //
    // // Initial load (in case paramMap doesn't emit on first load)
    // if (this.trackId) {
    //   this.loadFormData();
    // }
  }

  private loadFormData() {
    this.detailedFormPageService.getDetailedFormHeaderSectionInfo(this.trackId!)
      .pipe(take(1))
      .subscribe(data => {
          console.log(data);
          const patchData = {...data};// avoid modifying original
          if (patchData.submissionInfoSubmittedDate) {
            patchData.submissionInfoSubmittedDate = new Date(patchData.submissionInfoSubmittedDate);
          }
          if (patchData.submissionInfoCompletionDate) {
            patchData.submissionInfoCompletionDate = new Date(patchData.submissionInfoCompletionDate);
          }

          // Handle mergedRtuFormList array
          if (Array.isArray(patchData.mergedRtuFormList)) {
            const mergedArray = this.getFormArray('mergedRtuFormList');
            // Remove all existing items
            while (mergedArray.length > 0) {
              mergedArray.removeAt(0);
            }
            // Add a form group for each item
            patchData.mergedRtuFormList.forEach((item: any) => {
              mergedArray.push(this.fb.group({
                rtuTrackNumber: [item.rtuTrackNumber || null]
              }));
            });
          }

          this.form.patchValue(patchData);
        },
        error => {

        }
      )
  }

  private formInit() {
    const group: Record<string, any> = {};
    this.fields.forEach(field => {


      if (field.type === 'array') {
        group[field.name] = this.fb.array([this.createArrayItemGroup(field)]);
      } else {
        group[field.name] = field.required ? [null, Validators.required] : [null];
      }


      if (!this.groupedFields[field.sectionKey!]) {
        this.groupedFields[field.sectionKey!] = [];
      }
      this.groupedFields[field.sectionKey!].push(field);
    });
    this.form = this.fb.group(group);
    this.form.disable();
  }

  createArrayItemGroup(field: any): FormGroup {
    const itemGroup: Record<string, any> = {};

    field.controls.forEach((control: any) => {
      itemGroup[control.name] = control.required
        ? [null, Validators.required]
        : [null];
    });

    return this.fb.group(itemGroup);
  }

  getFormArray(fieldName: string): FormArray {
    return this.form.get(fieldName) as FormArray;
  }

  addArrayItem(field: any): void {
    this.getFormArray(field.name).push(this.createArrayItemGroup(field));
  }

  removeArrayItem(fieldName: string, index: number): void {
    const formArray = this.getFormArray(fieldName);
    if (formArray.length > 1){
      formArray.removeAt(index)
    }
  }

  toggleEdit(): void {
    this.editMode = !this.editMode;
    if (this.editMode) {
      this.form.enable();
    } else {
      this.form.disable();
    }
  }

  onSubmit(): void {
    if (this.form.valid) {
      // console.log(this.form.value);
      this.toggleEdit();
    }
  }

  protected goToRtuDetailPage(value: string) {
    this.router.navigate(['forms', 'topbar-search', 'forms-detail', value]);
  }
}
