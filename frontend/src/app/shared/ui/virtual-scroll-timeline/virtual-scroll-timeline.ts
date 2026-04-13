import {ChangeDetectionStrategy, Component, EventEmitter, Input, Output, ViewChild} from '@angular/core';
import {TimelineEvent, TimelineLazyEvent} from '../../models/timelineEvent.model';
import {Scroller} from 'primeng/scroller';
import {DatePipe, NgClass} from '@angular/common';
import {Skeleton} from 'primeng/skeleton';

@Component({
  selector: 'app-virtual-scroll-timeline',
  standalone: true,
  imports: [
    Scroller,
    NgClass,
    Skeleton,
    DatePipe
  ],
  templateUrl: './virtual-scroll-timeline.html',
  styleUrl: './virtual-scroll-timeline.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class VirtualScrollTimeline {

  @ViewChild(Scroller) scroller!: Scroller;

  @Input() items: (TimelineEvent | null)[] = [];
  @Input() totalCount= 0;
  @Input() itemSize= 130;
  @Input() visibleCount= 3;
  @Input() loading=  false;
  @Input() width: string = '100%';
  @Input() height: string | null = null;
  @Input() dateFormat = 'yyyy-MM-dd HH:mm';
  @Input() emptyDescription = '';

  @Output() lazyLoadRange = new EventEmitter<TimelineLazyEvent>();

  onLazyLoad(event: {first?: number, last?: number}): void {

    // console.log('child onLazyLoad', event);
    if(this.loading){
      return;
    }

    const first = event.first ?? 0;
    const last = event.last || (first + this.visibleCount);
    const count = last - first;

    const slice = this.items.slice(first, last);
    const alreadyLoaded = slice.length === count && slice.every(item => item !== null);

    if(alreadyLoaded){
      return;
    }

    this.lazyLoadRange.emit({first, last, count});

  }

  get scrollerHeight(): string {
    return this.height ?? `${this.itemSize * this.visibleCount}px`;
  }

  scrollToTop(): void {
    if (this.scroller && typeof this.scroller.scrollToIndex === 'function') {
      this.scroller.scrollToIndex(0, 'smooth');
      return;
    }

    const contentEl = document.querySelector('.timeline-scroller');
    if (contentEl instanceof HTMLElement) {
      contentEl.scrollTop = 0;
    }
  }

}
