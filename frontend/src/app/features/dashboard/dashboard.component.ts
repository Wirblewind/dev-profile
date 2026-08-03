import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { AuthService } from '../../core/auth/auth.service';
import { DashboardStatsComponent } from '../../shared/components/dashboard-stats/dashboard-stats.component';
import { LanguageDistributionComponent } from '../../shared/components/language-distribution/language-distribution.component';
import { RecentRepositoriesComponent } from '../../shared/components/recent-repositories/recent-repositories.component';
import { DEMO_DASHBOARD } from '../../shared/demo/dashboard-demo.data';
import { DashboardSummary } from '../../shared/models/dashboard.model';
import { LoadingService } from '../../shared/services/loading.service';
import { DashboardService } from './dashboard.service';
import { DismissibleAlertComponent } from "../../shared/components/dismissible-alert/dismissible-alert.component";

@Component({
  selector: 'app-dashboard',
  imports: [DashboardStatsComponent, LanguageDistributionComponent, RecentRepositoriesComponent, DismissibleAlertComponent],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {

  private readonly dashboardService = inject(DashboardService);
  private readonly authService = inject(AuthService);
  private readonly loadingService = inject(LoadingService);

  private readonly dashboardSignal = signal<DashboardSummary | null>(null);
  public readonly isLoggedIn = computed(() => this.authService.user() !== null);
  public readonly dashboard = computed(() => this.isLoggedIn() ? this.dashboardSignal() : DEMO_DASHBOARD);

  private readonly loadingSignal = signal(true);
  public readonly loading = computed(() => this.isLoggedIn() && this.loadingSignal());

  private readonly errorMessageSignal = signal<string | null>(null);
  public readonly errorMessage = computed(() => this.isLoggedIn() ? this.errorMessageSignal() : null);

  public ngOnInit(): void {
    if (this.isLoggedIn()) {
      this.loadDashboard();
    }
  }

  public loadDashboard(): void {
    if (!this.isLoggedIn()) {
      return;
    }

    this.loadingSignal.set(true);
    this.errorMessageSignal.set(null);

    this.dashboardService.getDashboard()
      .pipe(
        finalize(() => this.loadingSignal.set(false))
      )
      .subscribe({
        next: dashboard => {
          this.dashboardSignal.set(dashboard);
        },
        error: () => {
          this.errorMessageSignal.set('The dashboard could not be loaded. Please try again.');
        }
      });
  }

  public loginWithGitHub(): void {
    this.loadingService.showSpinner('Redirecting to Login...');
    this.authService.loginWithGitHub();
  }
}