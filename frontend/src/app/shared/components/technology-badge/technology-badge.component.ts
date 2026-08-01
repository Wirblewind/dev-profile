import { Component, input } from '@angular/core';
import { FaIconComponent } from '@fortawesome/angular-fontawesome';
import { IconDefinition } from '@fortawesome/fontawesome-svg-core';

@Component({
  selector: 'app-technology-badge',
  imports: [FaIconComponent],
  templateUrl: './technology-badge.component.html'
})
export class TechnologyBadgeComponent {

  public readonly name = input.required<string>();
  public readonly url = input.required<string>();
  public readonly icon = input<IconDefinition | null>(null);
  public readonly imageUrl = input<string | null>(null);
}