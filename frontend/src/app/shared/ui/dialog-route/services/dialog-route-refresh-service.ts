import {Injectable, signal, WritableSignal} from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class DialogRouteRefreshService {

  // readonly versions  = signal<Record<string, number>>({});
  //
  // // here each version is a signal that can be used to trigger change detection in components that depend on it. When a component needs to refresh, it can call the trigger method with a specific key, which will update the version for that key and cause any dependent components to re-render.
  // version(key: string): number{
  //   return this.versions()[key] ?? 0;
  // }
  //
  // trigger(key: string): void {
  //   this.versions.update(v => ({
  //     ...v,
  //     [key]: (v[key] ?? 0) + 1
  //   }));
  // }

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
