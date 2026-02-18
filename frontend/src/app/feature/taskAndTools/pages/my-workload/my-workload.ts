import {Component, inject, OnInit} from '@angular/core';
import {PanelModule} from 'primeng/panel';
import {CardModule} from 'primeng/card';
import {MyWorkloadService} from '../../services/my-workload-service';
import {FormViewRow} from '../../../rtuse-forms/services/form-view-service.model';

@Component({
  selector: 'app-my-workload',
  imports: [PanelModule, CardModule],
  templateUrl: './my-workload.html',
  styleUrl: './my-workload.css',
})
export class MyWorkload implements OnInit {


  private myWorkloadService = inject(MyWorkloadService);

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
    })

    this.clearedFormsByCurrentUser$.subscribe(clearedForms => {
      this.clearedForms = clearedForms;
    })

    this.formsByCurrentUserWithMonitorApp$.subscribe(monitorAppForms => {
      this.monitorAppForms = monitorAppForms;
    })

    this.formsWithRegulatoryAssigned$.subscribe(formsWithRegulatoryAssignedForms => {
      this.regulatoryAssignedForms = formsWithRegulatoryAssignedForms;
    })

  }


}
