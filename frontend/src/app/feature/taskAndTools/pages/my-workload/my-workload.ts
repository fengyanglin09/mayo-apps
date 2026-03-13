import {Component, inject, OnInit} from '@angular/core';
import { DatePipe } from '@angular/common';
import {PanelModule} from 'primeng/panel';
import {CardModule} from 'primeng/card';
import {AccordionModule} from 'primeng/accordion';
import {TableModule} from 'primeng/table';
import {RouterLink} from '@angular/router';
import {MyWorkloadService} from '../../services/my-workload-service';
import {FormViewRow} from '../../../rtuse-forms/services/form-view-service.model';
import { ChangeDetectorRef } from '@angular/core';

@Component({
  selector: 'app-my-workload',
  imports: [PanelModule, CardModule, AccordionModule, TableModule, RouterLink, DatePipe],
  templateUrl: './my-workload.html',
  styleUrl: './my-workload.css',
  standalone: true
})
export class MyWorkload implements OnInit {


  showActive = false;
  showMonitor = false;
  showCleared = false;

  private myWorkloadService = inject(MyWorkloadService);
  private cdr = inject(ChangeDetectorRef);

  protected formsWithRegulatoryAssigned$ = this.myWorkloadService.getAllFormsWithRegulatoryAssigned();

  protected formsByCurrentUserWithMonitorApp$ =  this.myWorkloadService.getAllFormsByCurrentUserAndTypeWithMonitorApp("RTU");

  protected activeFormsByCurrentUser$ = this.myWorkloadService.getAllFormsByCurrentUserAndTypeAndPhase("RTU", "Active");

  protected clearedFormsByCurrentUser$ = this.myWorkloadService.getAllFormsByCurrentUserAndTypeAndPhase("RTU", "Cleared");


  activeForms: FormViewRow[] = [];
  clearedForms: FormViewRow[] = [];
  monitorAppForms: FormViewRow[] = [];
  regulatoryAssignedForms: FormViewRow[] = [];

  ngOnInit(): void {



    this.activeFormsByCurrentUser$.subscribe(forms => {
      this.activeForms = forms;
      this.cdr.detectChanges();
    })

    this.clearedFormsByCurrentUser$.subscribe(clearedForms => {
      this.clearedForms = clearedForms;
      this.cdr.detectChanges();
    })

    this.formsByCurrentUserWithMonitorApp$.subscribe(monitorAppForms => {
      this.monitorAppForms = monitorAppForms;
      this.cdr.detectChanges();
    })

    this.formsWithRegulatoryAssigned$.subscribe(formsWithRegulatoryAssignedForms => {
      this.regulatoryAssignedForms = formsWithRegulatoryAssignedForms;
      this.cdr.detectChanges();
    })

  }


}
