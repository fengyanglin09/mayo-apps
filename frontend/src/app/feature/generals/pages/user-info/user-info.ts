import {Component, inject, OnInit} from '@angular/core';
import {UserService} from '../../services/user.service';
import {AppUser} from '../../../../shared/models/appUser.model';

@Component({
  selector: 'app-user-info',
  imports: [],
  templateUrl: './user-info.html',
  styleUrl: './user-info.css',
})
export class UserInfo implements OnInit {


  protected userService = inject(UserService);

  userInfo: AppUser[] = [];

  ngOnInit(): void {
    this.userService.getAllUsers().subscribe(
      users => {
        this.userInfo = users;
      }
    )
  }

}
