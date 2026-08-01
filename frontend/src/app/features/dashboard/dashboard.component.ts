import { Component, inject, OnInit, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { DashboardSummary } from '../../shared/models/dashboard.model';
import { DashboardService } from './dashboard.service';
import { RecentRepositoriesComponent } from '../../shared/components/recent-repositories/recent-repositories.component';
import { LanguageDistributionComponent } from '../../shared/components/language-distribution/language-distribution.component';
import { DashboardStatsComponent } from '../../shared/components/dashboard-stats/dashboard-stats.component';

@Component({
  selector: 'app-dashboard',
  imports: [DashboardStatsComponent, LanguageDistributionComponent, RecentRepositoriesComponent],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {

  private readonly dashboardService = inject(DashboardService);

  private readonly dashboardSignal = signal<DashboardSummary | null>(null);
  public readonly dashboard = this.dashboardSignal.asReadonly();

  private readonly loadingSignal = signal(true);
  public readonly loading = this.loadingSignal.asReadonly();

  private readonly errorMessageSignal = signal<string | null>(null);
  public readonly errorMessage = this.errorMessageSignal.asReadonly();


  public ngOnInit(): void {
    this.loadDashboard();
  }

  public loadDashboard(): void {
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
}