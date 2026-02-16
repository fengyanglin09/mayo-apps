import {ChangeDetectorRef, Component, inject, OnInit, ViewChild} from '@angular/core';
import {LabDivisionSiteService} from '../../services/lab-division-site.service';
import {DivisionDto, LaboratoryDto} from '../../../../shared/models/laboratory.model';
import {Table, TableLazyLoadEvent, TableModule} from 'primeng/table';
import {FormsModule} from '@angular/forms';
import {AccordionModule} from 'primeng/accordion';

@Component({
  selector: 'app-division-and-labs',
  imports: [
    TableModule,
    FormsModule,
    AccordionModule],
  templateUrl: './division-and-labs.html',
  styleUrl: './division-and-labs.css',
  standalone: true
})
export class DivisionAndLabs implements OnInit {

  @ViewChild('activeLabsTable') activeLabsTable!: Table;
  @ViewChild('inActiveLabsTable') inActiveLabsTable!: Table;
  @ViewChild('activeDivisionsTable') activeDivisionsTable!: Table;
  @ViewChild('inActiveDivisionsTable') inActiveDivisionsTable!: Table;
  private cdr = inject(ChangeDetectorRef);
  private labService =  inject(LabDivisionSiteService);

  activeLabs: LaboratoryDto[] = [];
  inActiveLabs: LaboratoryDto[] = [];
  activeDivisions: DivisionDto[] = [];
  inActiveDivisions: DivisionDto[] = [];

  ngOnInit(): void {
  }

  loadActiveLabsLazy(event?: TableLazyLoadEvent | null){
    this.labService.getLaboratories(true)
            .subscribe(response => {
                this.activeLabs = response
                this.cdr.detectChanges();
            });
  }
  loadInActiveLabsLazy(event?: TableLazyLoadEvent | null){
    this.labService.getLaboratories(false)
            .subscribe(response => {
                this.inActiveLabs = response
                this.cdr.detectChanges();
            });
  }
  loadActiveDivisionsLazy(event?: TableLazyLoadEvent | null){
    this.labService.getDivisions(true)
            .subscribe(response => {
                this.activeDivisions = response
                this.cdr.detectChanges();
            });
  }
  loadInActiveDivisionsLazy(event?: TableLazyLoadEvent | null){
    this.labService.getDivisions(false)
            .subscribe(response => {
                this.inActiveDivisions = response
                this.cdr.detectChanges();
            });
  }
}
