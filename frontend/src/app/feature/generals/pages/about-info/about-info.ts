import {Component, inject, OnInit} from '@angular/core';
import {AppConfigurationService} from '../../../../core/services/app-configuration';

@Component({
  selector: 'app-about-info',
  imports: [],
  templateUrl: './about-info.html',
  styleUrl: './about-info.css',
  standalone: true
})
export class AboutInfo implements OnInit {

    protected appPropService = inject(AppConfigurationService);

    ngOnInit(): void {

    }

}
