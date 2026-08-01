import { Component, input } from '@angular/core';
import { DashboardSummary } from '../../models/dashboard.model';

@Component({
  selector: 'app-dashboard-stats',
  imports: [],
  templateUrl: './dashboard-stats.component.html'
})
export class DashboardStatsComponent {

  public readonly dashboard = input.required<DashboardSummary>();
  public readonly compact = input(false);
}