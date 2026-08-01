import { Component, input } from '@angular/core';
import { LanguageSummary } from '../../models/dashboard.model';

@Component({
  selector: 'app-language-distribution',
  imports: [],
  templateUrl: './language-distribution.component.html'
})
export class LanguageDistributionComponent {

  public readonly languages = input.required<LanguageSummary[]>();
  public readonly compact = input(false);
}