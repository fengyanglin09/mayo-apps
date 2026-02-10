import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {LabDivisionSiteService} from '../../services/lab-division-site.service';
import {DivisionDto, LaboratoryDto} from '../../../../shared/models/laboratory.model';

@Component({
  selector: 'app-division-and-labs',
  imports: [ CommonModule],
  templateUrl: './division-and-labs.html',
  styleUrl: './division-and-labs.css',
  standalone: true
})
export class DivisionAndLabs implements OnInit {

  private cdr = inject(ChangeDetectorRef);
  private labService =  inject(LabDivisionSiteService);

  activeLabs: LaboratoryDto[] = [];
  inActiveLabs: LaboratoryDto[] = [];
  activeDivisions: DivisionDto[] = [];
  inActiveDivisions: DivisionDto[] = [];

  ngOnInit(): void {

    this.labService.getLaboratories(true)
      .subscribe(
        next => {
            this.activeLabs = next;
        }
      )
    this.labService.getLaboratories(false)
      .subscribe(
        next => {
            this.inActiveLabs = next;
        }
      )
      this.labService.getDivisions(true)
      .subscribe(
        next => {
            this.activeDivisions = next;
        }
      )
      this.labService.getDivisions(false)
      .subscribe(
        next => {
            this.inActiveDivisions = next;
        }
      )
  }
  
  toggle(id: string){
    const el =  document.getElementById(id);
    if(el){
      el.classList.toggle('hidden')
    }
    const el1 =  document.getElementById(`${id}TitleExpand`);
    if(el1){
      el1.classList.toggle('hidden')
    }
    const el2 =  document.getElementById(`${id}TitleCollapse`);
    if(el2){
      el2.classList.toggle('hidden')
    }
  }
}
