import { Component } from '@angular/core';
import { PanelModule } from 'primeng/panel';
import { CardModule } from 'primeng/card';

@Component({
  selector: 'app-my-workload',
  imports: [PanelModule, CardModule],
  templateUrl: './my-workload.html',
  styleUrl: './my-workload.css',
})
export class MyWorkload {

}
