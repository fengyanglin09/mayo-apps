import {Component, Input} from '@angular/core';

import {NgClass, NgStyle} from '@angular/common';
import {AppStyle} from '../../models/app.configuration.model';


@Component({
  selector: 'app-environment-ribbon',
  imports: [
    NgStyle,
    NgClass
  ],
  templateUrl: './app.environment-ribbon.html',
  standalone: true,
  styleUrl: './app.environment-ribbon.scss'
})
export class AppEnvironmentRibbon {

  @Input() label: string = '';
  @Input() style: AppStyle;
  @Input() styleClass: string | undefined;
  @Input() visible: boolean = false;

}
