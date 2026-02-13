import {Component, inject, OnInit} from '@angular/core';
import { DatePipe, JsonPipe } from '@angular/common';
import {UserService} from '../../services/user.service';
import {AppUser} from '../../../../shared/models/appUser.model';
import { TableModule } from 'primeng/table';
import { BadgeModule } from 'primeng/badge';

@Component({
  selector: 'app-user-info',
  imports: [TableModule, BadgeModule, DatePipe],
  templateUrl: './user-info.html',
  styleUrl: './user-info.css',
  providers: [DatePipe]
})
export class UserInfo implements OnInit {


  protected userService = inject(UserService);

  userInfo: AppUser[] = [];
  get users() { return this.userInfo; }

  ngOnInit(): void {
    this.userService.getAllUsers().subscribe(
      users => {
        this.userInfo = users;
      }
    )
  }

}
