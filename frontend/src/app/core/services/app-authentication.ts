import { Injectable } from '@angular/core';
import {Router} from '@angular/router';
import {BehaviorSubject, catchError, delay, filter, map, Observable, of, switchMap} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {AppUser} from '../../shared/models/appUser.model';

@Injectable({
  providedIn: 'root',
})
export class AppAuthenticationService {


  constructor(private http: HttpClient) {
  }

  private authState$ = new BehaviorSubject<boolean | null>(null);

  private appUser$ = new BehaviorSubject<AppUser | null>(null);


  loadAuthenticationState() {
    this.isAuthenticated().subscribe(isAuth => {
      this.authState$.next(isAuth);
    });
  }

  loadAuthenticatedUser() {
    this.authState$.pipe(
      filter(isAuth => isAuth !== null && isAuth),
      switchMap(() =>
        this.getAuthenticatedUser()
      )
    ).subscribe(user => {
        this.appUser$.next(user);
      });
    // this.getAuthenticatedUser().subscribe(user => {
    //   this.appUser$.next(user);
    // });
  }

  get auth$(): Observable<boolean> {
    return this.authState$.pipe(
      filter(state => state !== null), // wait until a real value
      map(state => state as boolean)
    );
  }

  get user$(): Observable<AppUser> {
    return this.appUser$.pipe(
      filter(state => state !== null),
      map(state => state as AppUser)
    )
  }


  private isAuthenticated(): Observable<boolean> {
    return this.http.get('/api/auth/authentication-status', { observe: 'response' })
      .pipe(
        map(res => res.status === 200),
        catchError(() => of(false))
      );
  }

  private getAuthenticatedUser(): Observable<AppUser | null> {
    return this.http.get<AppUser>('/api/auth/me').pipe(
      catchError(() => of(null))
    );
  }


  login(): void {

    window.location.assign('/appAuthenticate');
  }

  logout(): void {

    window.location.assign('/appLogin');
  }

  getUserPhoto(appUser: AppUser) {
    if (!appUser?.photo) return undefined;
    if (typeof appUser.photo === 'string') {
      // Already base64, just return as data URL
      return `data:image/png;base64,${appUser.photo}`;
    }
    const byteArray = new Uint8Array(appUser.photo);
    let binary = '';
    for (let i = 0; i < byteArray.length; i++) {
      binary += String.fromCharCode(byteArray[i]);
    }
    const base64String = btoa(binary);
    return `data:image/png;base64,${base64String}`;
  }


}
