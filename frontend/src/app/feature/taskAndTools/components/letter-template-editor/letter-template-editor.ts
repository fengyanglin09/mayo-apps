import {Component, inject, OnInit} from '@angular/core';
import {FormBuilder, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {DynamicDialogConfig, DynamicDialogRef} from 'primeng/dynamicdialog';
import {Button} from 'primeng/button';
import {QuillEditorComponent} from 'ngx-quill';
import {JsonPipe} from '@angular/common';
import {ResponseLetterService} from '../../services/response-letter.service';
import {ResponseLetterRow} from '../../services/response-letter.model';
import {MessageService} from 'primeng/api';


@Component({
  selector: 'app-letter-template-editor',
  imports: [
    Button,
    QuillEditorComponent,
    FormsModule,
    ReactiveFormsModule,
    JsonPipe
  ],
  templateUrl: './letter-template-editor.html',
  styleUrl: './letter-template-editor.css',
  standalone: true
})
export class LetterTemplateEditor implements OnInit {


  private fb = inject(FormBuilder);
  private ref = inject(DynamicDialogRef);
  private config = inject(DynamicDialogConfig);
  private responseLetterService = inject(ResponseLetterService);
  private messageService = inject(MessageService);


  editorModules = {
    toolbar: [
      ['bold', 'italic', 'underline', 'strike'],        // toggled buttons
      // ['blockquote', 'code-block'],
      [{ 'header': 1 }, { 'header': 2 }],               // custom button values
      [{ 'list': 'ordered'}, { 'list': 'bullet' }],
      [{ 'script': 'sub'}, { 'script': 'super' }],      // superscript/subscript
      [{ 'indent': '-1'}, { 'indent': '+1' }],          // outdent/indent
      // [{ 'direction': 'rtl' }],                         // text direction
      [{ 'size': ['small', false, 'large', 'huge'] }],  // custom dropdown
      // [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
      [{ 'color': [] }, { 'background': [] }],          // dropdown with defaults
      // [{ 'font': [] }],
      [{ 'align': [] }],
      ['clean'],                                        // remove formatting
      // ['link', 'image', 'video']                        // link and image, video
    ]
  };

  form = this.fb.nonNullable.group({
    templateSubject: ['', Validators.required],
    templateContent: ['', Validators.required],
  });


  private templateId: number | null = null;
  private mode: 'create' | 'edit' | null = null;

  ngOnInit(): void {

    this.templateId = this.config.data?.['templateId'];
    this.mode = this.config.data?.['mode'];


    if(this.mode === 'edit' && this.templateId){
      this.responseLetterService.getById(this.templateId).subscribe(response => {
        this.form.patchValue({
          templateSubject: response.name || '',
          templateContent: response.templateTxt || '',
        })
      })
    }

    // if(mode === 'create' && id === -1){
    //
    // }

  }

  protected cancel() {
    this.ref.close(false);
  }


  protected save() {

    const letter: ResponseLetterRow = {

      id: null,
      updtUser:  null,
      updtTime: null,
      name: this.form.value.templateSubject || null,
      template: null,
      active: true,
      templateTxt: this.form.value.templateContent || null,
    };

    if(this.mode === 'edit' && this.templateId){
      this.responseLetterService.update(this.templateId, letter)
        .subscribe(response => {
          this.messageService.add({ severity: 'info', summary: 'Info', detail: 'change saved' });
            this.ref.close(true)
        },
          error => {
            console.log("hahaha")
            this.messageService.add({ severity: 'error', summary: 'Error', detail: 'change failed' });
            this.ref.close(false)
          }
        )
    }
    else if (this.mode === 'create'){
      this.responseLetterService.create(letter)
        .subscribe(response => {
          this.messageService.add({ severity: 'success', summary: 'Success', detail: 'change saved' });
            this.ref.close(true)
        },
          error => {
            console.log("hahaha")
            this.messageService.add({ severity: 'error', summary: 'Error', detail: 'change failed' });
            this.ref.close(false)
          })
    }

  }
}
