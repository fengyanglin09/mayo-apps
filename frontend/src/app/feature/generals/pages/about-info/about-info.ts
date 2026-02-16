import { AfterViewInit, ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { PanelModule  } from 'primeng/panel';
import { TagModule  } from 'primeng/tag';
import { DividerModule  } from 'primeng/divider';
import {AppConfigurationService} from '../../../../core/services/app-configuration';
import {AsyncPipe} from '@angular/common';

@Component({
  selector: 'app-about-info',
  imports: [PanelModule, TagModule, DividerModule, AsyncPipe],
  templateUrl: './about-info.html',
  styleUrl: './about-info.css',
  standalone: true
})
export class AboutInfo implements OnInit {

  protected appPropService = inject(AppConfigurationService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    this.cdr.detectChanges()
  }
}
