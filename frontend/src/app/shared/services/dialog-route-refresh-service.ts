import {Injectable, signal, WritableSignal} from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class DialogRouteRefreshService {

  private signals = new Map<string, WritableSignal<number>>();

  signal(key: string) {
    if (!this.signals.has(key)) {
      this.signals.set(key, signal(0));
    }
    return this.signals.get(key)!;
  }

  trigger(key: string): void {
    this.signal(key)?.update(v=>v+1);
  }

}
