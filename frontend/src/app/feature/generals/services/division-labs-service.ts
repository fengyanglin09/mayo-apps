import {inject, Injectable} from '@angular/core';
import {Observable, of} from 'rxjs';
import { ApiClientService } from '../../../core/http/api-client.service';
import { DivisionLabsModel } from './division-labs-service.model';

@Injectable({
  providedIn: 'root',
})
export class DivisionLabsService {

  private apiClient = inject(ApiClientService);

  getAboutInfo(): Observable<DivisionLabsModel> {
    
    const divLabs: DivisionLabsModel = {
      activeDivisions: ['Anatomic Pathology', 'Clinical Biochemistry', 'Experimental Pathology'],
      inActiveDivisions: ['Non-DLMP', 'Non-Rochester Sites', 'Transfusion Medicine'],
      activeLabs: [ {lab: 'Antibody Immunology', division: 'Transfusion Medicine'},
        {lab: 'Apheresis', division: 'Clinical Biochemistry and Immunology'},
        {lab: 'Arizona', division: 'Non-Rochester Sites'}
      ],
      inActiveLabs: [ {lab: 'Autotransfusion', division: 'Transfusion Medicine'},
        {lab: 'Bacteriology', division: 'Clinical Biochemistry and Immunology'},
        {lab: 'Arizona', division: 'Clinical Microbiology'}
      ]
    }

    return of(divLabs);
    //return this.apiClient.get<AboutInfoModel>('api/division-labs');
  }

}
