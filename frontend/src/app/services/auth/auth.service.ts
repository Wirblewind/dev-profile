import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { User } from './user.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private userSubject = new BehaviorSubject<User | null>(null);

  public user$ = this.userSubject.asObservable();

  public constructor(private http: HttpClient) {}

  public loadUser(): Observable<User> {
    return this.http.get<User>('http://localhost:8080/users/me', { withCredentials: true })
      .pipe(
        tap(user => {
          this.userSubject.next(user);
        })
      );
  }

  public logout() {
    this.userSubject.next(null);
  }

  public isLoggedIn(): boolean {
    return this.userSubject.value !== null;
  }
}