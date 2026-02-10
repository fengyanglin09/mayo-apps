import {Component, inject, OnInit} from '@angular/core';
import {LabDivisionSiteService} from '../../services/lab-division-site.service';
import {LaboratoryDto} from '../../../../shared/models/laboratory.model';

@Component({
  selector: 'app-division-and-labs',
  imports: [],
  templateUrl: './division-and-labs.html',
  styleUrl: './division-and-labs.css',
  standalone: true
})
export class DivisionAndLabs implements OnInit {

    private labService =  inject(LabDivisionSiteService);

    labDto: LaboratoryDto[] = [];

    ngOnInit(): void {

      this.labService.getLaboratories(true)
        .subscribe(
          next => {
              this.labDto = next;
              console.log('Active Laboratories:', next);
          }
        )


    }

}
