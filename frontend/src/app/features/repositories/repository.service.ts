import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Repository, RepositorySyncResult } from './repository.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class RepositoryService {
  private readonly http = inject(HttpClient);

  public getRepositories(): Observable<Repository[]> {
    return this.http.get<Repository[]>(`${environment.apiUrl}/users/me/repositories`, { withCredentials: true });
  }

  public synchronizeRepositories(): Observable<RepositorySyncResult> {
    return this.http.post<RepositorySyncResult>(`${environment.apiUrl}/users/me/sync`, {}, { withCredentials: true });
  }
}