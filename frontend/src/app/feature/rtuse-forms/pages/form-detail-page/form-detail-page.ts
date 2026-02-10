import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-form-detail-page',
  standalone: true,
  imports: [],
  templateUrl: './form-detail-page.html',
  styleUrl: './form-detail-page.css',
})
export class FormDetailPage {
  trackId: string | null = null;
  type: string | null = null;

  constructor(private route: ActivatedRoute) {
    // Walk up the route tree to find both params
    this.route.pathFromRoot.forEach(r => {
      r.paramMap.subscribe(params => {
        if (params.has('trackId')) {
          this.trackId = params.get('trackId');
        }
        if (params.has('type')) {
          this.type = params.get('type');
        }
      });
    });
  }
}
