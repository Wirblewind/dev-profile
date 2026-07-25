import { Component, inject, Signal, signal } from '@angular/core';
import { AuthService } from '../../core/auth/auth.service';
import { User } from '../../core/auth/user.model';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-root',
  imports: [],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {
  public authService = inject(AuthService);
  public user: Signal<User | null> = this.authService.user;

  public loginWithGithub(): void {
    window.location.href =
      `${environment.apiUrl}/oauth2/authorization/github`;
  }
}
