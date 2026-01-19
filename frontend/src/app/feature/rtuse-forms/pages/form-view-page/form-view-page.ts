import {Component, inject, OnInit} from '@angular/core';
import {FormViewService} from '../../services/form-view-service';
import {FormViewRow} from '../../services/form-view-service.model';
import {TableLazyLoadEvent} from 'primeng/table';
import {Subject, switchMap} from 'rxjs';
import {UntilDestroy, untilDestroyed} from '@ngneat/until-destroy';

@UntilDestroy()
@Component({
  selector: 'app-form-view-page',
  imports: [],
  templateUrl: './form-view-page.html',
  styleUrl: './form-view-page.css',
})
export class FormViewPage implements OnInit {


  private formViewService = inject(FormViewService);

  formView: FormViewRow[] = [];

  loadFormViewTrigger$ = new Subject<TableLazyLoadEvent | null>();


  ngOnInit(): void {
    this.loadFormViewTrigger$
      .pipe(untilDestroyed(this))
      .pipe(
        switchMap(trigger => {
          return this.formViewService.getFormView('undefined', 'null', 2);
        })
      )
      .subscribe(response => {
        this.formView = response.items;
      });

    this.loadFormViewLazy(null);
  }


  loadFormViewLazy(event?: TableLazyLoadEvent | null){
      this.loadFormViewTrigger$.next(event ?? null);
  }


}
