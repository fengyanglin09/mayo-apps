import { AfterViewInit, ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { AboutInfoService } from '../../services/about-info-service';
import { AboutInfoModel } from '../../services/about-info-service.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-about-info',
  imports: [CommonModule],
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
