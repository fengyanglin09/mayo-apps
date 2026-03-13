import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormControl, FormGroup, ReactiveFormsModule} from '@angular/forms';
import {Button} from 'primeng/button';
import {Select} from 'primeng/select';
import {DatePicker} from 'primeng/datepicker';
import {Router} from '@angular/router';


interface FieldConfig {
  name: string;
  label: string;
  type: 'text' | 'select' | 'date';
  options?: { value?: string; label: string }[]; // For select fields
}


@Component({
  selector: 'app-advanced-search-page',
  imports: [
    ReactiveFormsModule,
    Button,
    Select,
    DatePicker
  ],
  templateUrl: './advanced-search-page.html',
  styleUrl: './advanced-search-page.css',
  standalone: true
})
export class AdvancedSearchPage implements OnInit {

    constructor(private fb: FormBuilder, private router: Router) {}

    form!: FormGroup;

    fields: FieldConfig[] = [
      {name:'trackingNumber', label: 'Tracking #', type: 'text'},
      {name: 'testName', label: 'Test Name', type: 'text'},
      {name: 'consultantSiteName', label: 'Site', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'Rochester', label: 'Rochester'},
          {value: 'Florida', label: 'Florida'},
          {value: 'Arizona', label: 'Arizona'},
          {value: 'Other', label: 'Other'},
        ]},
      {name: 'submittedDt_from', label: 'Submission From Date', type: 'date'},
      {name: 'submittedDt_to', label: 'Submission To Date', type: 'date'},
      {name: 'submitterName', label: 'Submitter Name', type: 'text'},
      {name: 'assignedLiaisonName', label: 'Assigned Liaison Name', type: 'text'},
      {name: 'consultantName', label: 'Primary Consultant Name', type: 'text'},
      {name: 'consultant2Name', label: 'Other Consultant Name', type: 'text'},
      {name: 'phase', label: 'Phase', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'Active', label: 'Active'},
          {value: 'Waiting for prioritization', label: 'Waiting for prioritization'},
          {value: 'Cleared', label: 'cleared'},
          {value: 'License Review', label: 'Licence Reviewed'},
          {value: 'Taken Off List', label: 'Taken Off List'},
          {value: 'Inactive', label: 'Inactive'},
          {value: 'Monitor Application', label: 'Monitor Application'},
        ]
      },
      {name: 'fdaApproved', label: 'Is FDA Approved', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'true', label: 'Yes'},
          {value: 'false', label: 'No'},
        ]
      },
      {name: 'pcrBasedTest', label: 'Is PCR', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'true', label: 'Yes'},
          {value: 'false', label: 'No'},
        ]
      },
      {name: 'mlpaBasedTest', label: 'Is MIPa', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'true', label: 'Yes'},
          {value: 'false', label: 'No'},
        ]
      },
      {name: 'luminexPlatform', label: 'Is Luminex', type: 'select',
       options: [
         // {value: undefined, label: 'None'},
          {value: 'true', label: 'Yes'},
          {value: 'false', label: 'No'},
       ]
      },
      {name: 'TestType', label: 'ExistingModifications', type: 'select',
        options: [
          // {value: undefined, label: 'None'},
          {value: 'Mod', label: 'Yes'},
          {value: 'New', label: 'No'},
        ]
      },
      {name: 'notes', label: 'Notes', type: 'text'},
      {name: 'analytes', label: 'Analytes', type: 'text'},
    ];


    ngOnInit(): void {
        const group: any = {};

        this.fields.forEach(field => {
          group[field.name] = new FormControl('');
        })

        this.form = this.fb.group(group);

    }


    submit(): void {
        // Prepare query params with date fields as ISO strings
        const processed: any = {};
        for (const field of this.fields) {
            const value = this.form.value[field.name];
            if (field.type === 'date' && value instanceof Date) {
                processed[field.name] = value.toISOString();
            } else {
                processed[field.name] = value;
            }
        }
        this.router.navigate(['forms','advanced-search'], { queryParams: processed });
    }



}
