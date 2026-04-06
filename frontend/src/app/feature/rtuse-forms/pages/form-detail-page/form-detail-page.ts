import {Component, OnInit} from '@angular/core';
import {ActivatedRoute, Router, RouterOutlet} from '@angular/router';
import {Tab, TabList, Tabs} from 'primeng/tabs';
import {NgClass} from '@angular/common';

@Component({
  selector: 'app-form-detail-page',
  standalone: true,
  imports: [
    Tabs,
    RouterOutlet,
    TabList,
    Tab,
    NgClass
  ],
  templateUrl: './form-detail-page.html',
  styleUrl: './form-detail-page.css',
})
export class FormDetailPage implements OnInit {
  // trackId: string | null = null;
  // type: string | null = null;

  activeRoute = 'RTU Header';

  tabs = [
    {
      label: 'RTU Header',
      icon: 'pi pi-info-circle',
      route: 'header-section'
    },
    {
      label: 'RTU Form',
      icon: 'pi pi-align-justify',
      route: 'body-section'
    },
    {
      label: 'Form Status',
      icon: 'pi pi-check-circle',
      route: 'status-section'
    },
    {
      label: 'Original Form',
      icon: 'fa fa-file-alt',
      route: 'original-form-section'
    },
    {
      label: 'Response Letter',
      icon: 'pi pi-envelope',
      route: 'response-letter-section'
    }
  ];


  constructor(private route: ActivatedRoute, private router: Router) {
    // Walk up the route tree to find both params
    // this.route.pathFromRoot.forEach(r => {
    //   r.paramMap.subscribe(params => {
    //     if (params.has('trackId')) {
    //       this.trackId = params.get('trackId');
    //     }
    //     if (params.has('type')) {
    //       this.type = params.get('type');
    //     }
    //   });
    // });
  }


  ngOnInit(): void {

  }

  navigate(route: string, label: string) {
    this.activeRoute = label;
    this.router.navigate([route], {relativeTo: this.route});
  }

}
