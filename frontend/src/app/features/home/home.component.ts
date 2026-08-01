import { Component, DOCUMENT, inject, Signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FaIconComponent } from '@fortawesome/angular-fontawesome';
import { faGithub } from '@fortawesome/free-brands-svg-icons';
import { faChartColumn, faClock, faRotate } from '@fortawesome/free-solid-svg-icons';

import { AuthService } from '../../core/auth/auth.service';
import { User } from '../../core/auth/user.model';
import { LoadingService } from '../../shared/services/loading.service';
import { DashboardStatsComponent } from "../../shared/components/dashboard-stats/dashboard-stats.component";
import { LanguageDistributionComponent } from "../../shared/components/language-distribution/language-distribution.component";
import { RecentRepositoriesComponent } from "../../shared/components/recent-repositories/recent-repositories.component";
import { DEMO_DASHBOARD } from '../../shared/demo/dashboard-demo.data';
import { TechnologyBadgeComponent } from '../../shared/components/technology-badge/technology-badge.component';
import { TECHNOLOGIES } from './technology-badge.data';

@Component({
  selector: 'app-home',
  imports: [RouterLink, FaIconComponent, DashboardStatsComponent, LanguageDistributionComponent, RecentRepositoriesComponent, TechnologyBadgeComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {

  private readonly authService = inject(AuthService);
  private readonly loadingService = inject(LoadingService);

  public readonly user: Signal<User | null> = this.authService.user;
  public readonly demoDashboard = DEMO_DASHBOARD;
  public readonly previewLanguages = DEMO_DASHBOARD.topLanguages.slice(0, 3);
  public readonly previewRepositories = DEMO_DASHBOARD.recentRepositories.slice(0, 3);

  public readonly technologies = TECHNOLOGIES;

  public readonly faGithub = faGithub;
  public readonly faRotate = faRotate;
  public readonly faChartColumn = faChartColumn;
  public readonly faClock = faClock;

  private readonly document = inject(DOCUMENT);

  public loginWithGitHub(): void {
    this.loadingService.showSpinner('Redirecting to Login...');
    this.authService.loginWithGitHub();
  }

  public scrollToHowItWorks(): void {
    this.document.getElementById('how-it-works')?.scrollIntoView({
      behavior: 'smooth',
      block: 'start'
    });
  }
}