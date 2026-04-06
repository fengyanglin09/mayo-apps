import {Injectable, signal} from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class LoadingSignal {
  readonly active = signal(false);
  readonly message = signal('Processing...');

  show(message: string = 'Processing...'): void {
    this.message.set(message);
    this.active.set(true);

    // console.log("loading page...");
  }

  hide(){
    this.active.set(false);
  }

}
