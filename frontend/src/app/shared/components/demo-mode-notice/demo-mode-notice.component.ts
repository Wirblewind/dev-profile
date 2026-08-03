import { Component, input, output } from '@angular/core';

@Component({
  selector: 'app-demo-mode-notice',
  imports: [],
  templateUrl: './demo-mode-notice.component.html',
  styleUrl: './demo-mode-notice.component.css'
})
export class DemoModeNoticeComponent {

  public readonly message = input.required<string>();
  public readonly login = output<void>();
}