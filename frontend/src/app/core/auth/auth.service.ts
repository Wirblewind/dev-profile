import { inject, Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { catchError, Observable, of, tap, throwError } from 'rxjs';
import { User } from './user.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private userSignal = signal<User | null>(null);
  public user = this.userSignal.asReadonly();

  private initializedSignal = signal(false);
  public initialized = this.initializedSignal.asReadonly();

  private readonly http = inject(HttpClient);
  // private readonly router = inject(Router);

  public loadUser(): Observable<User | null> {
    return this.http.get<User>(`${environment.apiUrl}/users/me`, { withCredentials: true })
      .pipe(
        tap(user => {
          this.userSignal.set(user);
          this.initializedSignal.set(true);
          // this.router.navigate(["/home"]);
        }),
        catchError(error => {
          if (error.status === 401) {
            this.userSignal.set(null);
            this.initializedSignal.set(true);
            return of(null);
          }

          return throwError(() => error);
        })
      );
  }

  public loginWithGitHub(): void {
    window.location.href = `${environment.apiUrl}/oauth2/authorization/github`;
  }

  public logout(): Observable<void> {
    return this.http.post<void>(`${environment.apiUrl}/auth/logout`, {}, { withCredentials: true })
      .pipe(
        tap(() => {
          this.userSignal.set(null);
          // this.router.navigate(["/home"]);
        })
      );
  }

  public isLoggedIn(): boolean {
    return this.userSignal() !== null;
  }
}