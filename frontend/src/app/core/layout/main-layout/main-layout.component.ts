import { Component, inject, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { NavbarComponent } from '../navbar/navbar.component';
import { SpinnerComponent } from "../../../shared/components/spinner/spinner.component";
import { LoadingService } from '../../../shared/services/loading.service';

@Component({
  selector: 'main-layout',
  imports: [RouterOutlet, NavbarComponent, SpinnerComponent],
  templateUrl: './main-layout.component.html',
  styleUrl: './main-layout.component.css'
})
export class MainLayoutComponent {
  public loadingService = inject(LoadingService);
}
