import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { finalize, map, switchMap } from 'rxjs';

import { AuthService } from '../../core/auth/auth.service';
import { DismissibleAlertComponent } from '../../shared/components/dismissible-alert/dismissible-alert.component';
import { DemoModeNoticeComponent } from '../../shared/components/demo-mode-notice/demo-mode-notice.component';
import { LoadingService } from '../../shared/services/loading.service';
import { Repository } from './repository.model';
import { RepositoryService } from './repository.service';
import { DEMO_REPOSITORIES } from '../../shared/demo/repository-demo.data';

@Component({
  selector: 'app-repositories',
  imports: [DismissibleAlertComponent, DemoModeNoticeComponent],
  templateUrl: './repositories.component.html',
  styleUrl: './repositories.component.css'
})
export class RepositoriesComponent implements OnInit {

  private readonly repositoryService = inject(RepositoryService);
  private readonly authService = inject(AuthService);
  private readonly loadingService = inject(LoadingService);

  private readonly repositoriesSignal = signal<Repository[]>([]);
  public readonly isLoggedIn = computed(() => this.authService.user() !== null);
  public readonly repositories = computed(() => this.isLoggedIn() ? this.repositoriesSignal() : DEMO_REPOSITORIES);

  private readonly loadingSignal = signal(true);
  public readonly loading = computed(() => this.isLoggedIn() && this.loadingSignal());

  private readonly errorMessageSignal = signal<string | null>(null);
  public readonly errorMessage = computed(() => this.isLoggedIn() ? this.errorMessageSignal() : null);

  private readonly syncingSignal = signal(false);
  public readonly syncing = this.syncingSignal.asReadonly();

  private readonly syncMessageSignal = signal<string | null>(null);
  public readonly syncMessage = this.syncMessageSignal.asReadonly();

  private readonly syncErrorMessageSignal = signal<string | null>(null);
  public readonly syncErrorMessage = this.syncErrorMessageSignal.asReadonly();

  public ngOnInit(): void {
    if (this.isLoggedIn()) {
      this.loadRepositories();
    }
  }

  public loadRepositories(): void {
    if (!this.isLoggedIn()) {
      return;
    }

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

  public synchronizeRepositories(): void {
    if (!this.isLoggedIn() || this.syncing()) {
      return;
    }

    this.syncingSignal.set(true);
    this.syncMessageSignal.set(null);
    this.syncErrorMessageSignal.set(null);

    this.repositoryService.synchronizeRepositories()
      .pipe(
        switchMap(syncResult => this.repositoryService.getRepositories()
          .pipe(
            map(repositories => ({ syncResult, repositories }))
          )
        ),
        finalize(() => this.syncingSignal.set(false))
      )
      .subscribe({
        next: ({ syncResult, repositories }) => {
          this.repositoriesSignal.set(repositories);

          const unchangedRepositories =
            syncResult.fetchedRepositories
            - syncResult.createdRepositories
            - syncResult.updatedRepositories;

          this.syncMessageSignal.set(
            `Synchronized ${syncResult.fetchedRepositories} repositories: ${syncResult.createdRepositories} created, ${syncResult.updatedRepositories} updated and ${unchangedRepositories} unchanged.`
          );
        },
        error: () => {
          this.syncErrorMessageSignal.set('The repositories could not be synchronized. Please try again.');
        }
      });
  }

  public loginWithGitHub(): void {
    this.loadingService.showSpinner('Redirecting to Login...');
    this.authService.loginWithGitHub();
  }

  public dismissSyncMessage(): void {
    this.syncMessageSignal.set(null);
  }

  public dismissSyncErrorMessage(): void {
    this.syncErrorMessageSignal.set(null);
  }
}