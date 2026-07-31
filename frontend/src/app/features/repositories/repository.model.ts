export interface Repository {
  id: string;
  githubId: number;
  name: string;
  fullName: string;
  description: string | null;
  htmlUrl: string;
  primaryLanguage: string | null;
  stars: number;
  forks: number;
  fork: boolean;
  privateRepository: boolean;
  archived: boolean;
  githubCreatedAt: string;
  githubUpdatedAt: string;
  githubPushedAt: string | null;
  lastSyncedAt: string;
}

export interface RepositorySyncResult {
  fetchedRepositories: number;
  createdRepositories: number;
  updatedRepositories: number;
  synchronizedAt: string;
}