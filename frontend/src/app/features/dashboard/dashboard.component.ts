import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { DashboardSummary } from './dashboard.model';
import { DashboardService } from './dashboard.service';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  imports: [DatePipe],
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

  public readonly topLanguage = computed(() => this.dashboard()?.topLanguages[0] ?? null);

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