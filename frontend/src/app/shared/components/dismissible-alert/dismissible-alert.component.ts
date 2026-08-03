import { Component, input, output } from '@angular/core';

export type AlertVariant = 'success' | 'error' | 'info' | 'warning';

@Component({
  selector: 'app-dismissible-alert',
  imports: [],
  templateUrl: './dismissible-alert.component.html'
})
export class DismissibleAlertComponent {

  public readonly message = input.required<string>();
  public readonly variant = input<AlertVariant>('info');
  public readonly actionLabel = input<string | null>(null);
  public readonly dismissible = input(true);
  public readonly dismissLabel = input('Dismiss message');

  public readonly action = output<void>();
  public readonly dismissed = output<void>();
}