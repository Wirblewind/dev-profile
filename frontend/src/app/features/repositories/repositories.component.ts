import { Component, inject, OnInit, signal } from '@angular/core';
import { finalize } from 'rxjs';

import { Repository } from './repository.model';
import { RepositoryService } from './repository.service';

@Component({
  selector: 'app-repositories',
  imports: [],
  templateUrl: './repositories.component.html',
  styleUrl: './repositories.component.css'
})
export class RepositoriesComponent implements OnInit {

  private readonly repositoryService = inject(RepositoryService);

  private readonly repositoriesSignal = signal<Repository[]>([]);
  public readonly repositories = this.repositoriesSignal.asReadonly();

  private readonly loadingSignal = signal(true);
  public readonly loading = this.loadingSignal.asReadonly();

  private readonly errorMessageSignal = signal<string | null>(null);
  public readonly errorMessage = this.errorMessageSignal.asReadonly();

  public ngOnInit(): void {
    this.loadRepositories();
  }

  public loadRepositories(): void {
    this.loadingSignal.set(true);
    this.errorMessageSignal.set(null);

    this.repositoryService.getRepositories()
      .pipe(
        finalize(() => this.loadingSignal.set(false))
      )
      .subscribe({
        next: repositories => {
          this.repositoriesSignal.set(repositories);
        },
        error: () => {
          this.errorMessageSignal.set('The repositories could not be loaded. Please try again.');
        }
      });
  }
}