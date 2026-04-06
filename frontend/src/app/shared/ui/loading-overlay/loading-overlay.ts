import {Component, inject} from '@angular/core';
import {LoadingSignal} from '../../services/loading-signal';


@Component({
  selector: 'app-loading-overlay',
  imports: [],
  templateUrl: './loading-overlay.html',
  styleUrl: './loading-overlay.css',
})
export class LoadingOverlay {
  readonly loading = inject(LoadingSignal);



}
