import { AfterViewInit, ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { AboutInfoService } from '../../services/about-info-service';
import { AboutInfoModel } from '../../services/about-info-service.model';
import { PanelModule  } from 'primeng/panel';

@Component({
  selector: 'app-about-info',
  imports: [PanelModule],
  templateUrl: './about-info.html',
  styleUrl: './about-info.css',
  standalone: true
})
export class AboutInfo implements OnInit {
  
  private aboutService = inject(AboutInfoService);
  private cdr = inject(ChangeDetectorRef);
  aboutInfo!: AboutInfoModel;

  ngOnInit(): void {
    this.aboutService.getAboutInfo().subscribe(
      {
        next: (data: AboutInfoModel) => {
         this.aboutInfo = data; 
         this.cdr.detectChanges()
        },
        error: (error: any) => {
          // handle error
        },
        complete: () => {
        }
      }
    );
  }
}
