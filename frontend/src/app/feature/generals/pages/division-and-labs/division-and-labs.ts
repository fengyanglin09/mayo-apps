import { AfterViewInit, ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { DivisionLabsService } from '../../services/division-labs-service';
import { DivisionLabsModel } from '../../services/division-labs-service.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-division-and-labs',
  imports: [ CommonModule],
  templateUrl: './division-and-labs.html',
  styleUrl: './division-and-labs.css',
  standalone: true
})
export class DivisionAndLabs implements OnInit, AfterViewInit {

  private aboutService = inject(DivisionLabsService);
  private cdr = inject(ChangeDetectorRef);
  loading = true;
  divisionLabsModel!: DivisionLabsModel;

  ngAfterViewInit(): void {
  }

  ngOnInit(): void {
    this.aboutService.getAboutInfo().subscribe(
      {
        next: (data: DivisionLabsModel) => {
          this.divisionLabsModel = data; 
          this.cdr.detectChanges()
        },
        error: (error: any) => {
          // handle error
        },
        complete: () => {
          this.loading = false
        }
      }
    );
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
