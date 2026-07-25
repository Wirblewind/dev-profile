import { Component, inject, Signal } from '@angular/core';
import { AuthService } from '../../core/auth/auth.service';
import { User } from '../../core/auth/user.model';

@Component({
  selector: 'app-root',
  imports: [],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {
  // public authService = inject(AuthService);
  // public user: Signal<User | null> = this.authService.user;
}
