import { Repository } from '../../features/repositories/repository.model';
import { DEMO_DASHBOARD } from '../../shared/demo/dashboard-demo.data';

export const DEMO_REPOSITORIES: Repository[] = DEMO_DASHBOARD.recentRepositories.map((repository, index) => ({
  id: repository.id,
  githubId: index + 1,
  name: repository.name,
  fullName: repository.fullName,
  description: `Example ${repository.primaryLanguage ?? 'software'} repository used for the public DevProfile demo.`,
  htmlUrl: repository.htmlUrl,
  primaryLanguage: repository.primaryLanguage,
  stars: repository.stars,
  forks: repository.forks,
  fork: false,
  privateRepository: false,
  archived: false,
  githubCreatedAt: '2025-01-01T12:00:00Z',
  githubUpdatedAt: repository.githubUpdatedAt,
  githubPushedAt: repository.githubUpdatedAt,
  lastSyncedAt: repository.githubUpdatedAt
}));