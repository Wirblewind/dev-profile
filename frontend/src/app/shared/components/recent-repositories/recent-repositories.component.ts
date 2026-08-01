import { DatePipe } from '@angular/common';
import { Component, input } from '@angular/core';
import { RecentRepositorySummary } from '../../models/dashboard.model';

@Component({
  selector: 'app-recent-repositories',
  imports: [DatePipe],
  templateUrl: './recent-repositories.component.html'
})
export class RecentRepositoriesComponent {

  public readonly repositories = input.required<RecentRepositorySummary[]>();
  public readonly compact = input(false);
}