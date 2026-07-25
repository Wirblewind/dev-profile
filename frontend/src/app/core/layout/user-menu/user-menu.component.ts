import { Component, inject, signal, Signal } from "@angular/core";
import { AuthService } from "../../auth/auth.service";
import { User } from "../../auth/user.model";
import { environment } from "../../../../environments/environment";
import { FaIconComponent } from '@fortawesome/angular-fontawesome';
import { faGithub } from '@fortawesome/free-brands-svg-icons';
import { faUser } from '@fortawesome/free-solid-svg-icons';
import { LoadingService } from "../../../shared/services/loading.service";

@Component({
  selector: 'user-menu',
  imports: [FaIconComponent],
  templateUrl: './user-menu.component.html',
  styleUrl: './user-menu.component.css'
})
export class UserMenuComponent {
    public authService = inject(AuthService);
    public loadingService = inject(LoadingService);

    public user: Signal<User | null> = this.authService.user;

    public faGithub = faGithub;
    public faUser = faUser;

    public loginWithGithub(): void {
        this.loadingService.showSpinner("Redirecting to Login...");

        window.location.href =
            `${environment.apiUrl}/oauth2/authorization/github`;
    }

    public logout(): void {
        this.authService.logout().subscribe();
    }
}