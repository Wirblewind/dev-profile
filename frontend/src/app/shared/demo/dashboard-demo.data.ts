import { DashboardSummary } from '../models/dashboard.model';

export const DEMO_DASHBOARD: DashboardSummary = {
  repositoryCount: 24,
  totalStars: 7,
  totalForks: 3,
  topLanguages: [
    {
      language: 'TypeScript',
      repositoryCount: 6
    },
    {
      language: 'Java',
      repositoryCount: 4
    },
    {
      language: 'CSS',
      repositoryCount: 2
    },
    {
      language: 'C#',
      repositoryCount: 2
    },
    {
      language: 'JavaScript',
      repositoryCount: 1
    }
  ],
  recentRepositories: [
    {
      id: 'demo-dev-profile',
      name: 'dev-profile',
      fullName: 'demo/dev-profile',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'TypeScript',
      stars: 4,
      forks: 1,
      githubUpdatedAt: '2026-07-31T18:00:00Z'
    },
    {
      id: 'demo-spring-api',
      name: 'spring-api',
      fullName: 'demo/spring-api',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'Java',
      stars: 2,
      forks: 1,
      githubUpdatedAt: '2026-07-28T18:00:00Z'
    },
    {
      id: 'demo-component-library',
      name: 'component-library',
      fullName: 'demo/component-library',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'TypeScript',
      stars: 1,
      forks: 1,
      githubUpdatedAt: '2026-07-24T18:00:00Z'
    },
    {
      id: 'demo-rest-service',
      name: 'rest-service',
      fullName: 'demo/rest-service',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'Java',
      stars: 0,
      forks: 0,
      githubUpdatedAt: '2026-07-20T18:00:00Z'
    },
    {
      id: 'demo-dashboard-ui',
      name: 'dashboard-ui',
      fullName: 'demo/dashboard-ui',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'CSS',
      stars: 0,
      forks: 0,
      githubUpdatedAt: '2026-07-18T18:00:00Z'
    },
    {
      id: 'demo-authentication',
      name: 'authentication-service',
      fullName: 'demo/authentication-service',
      htmlUrl: 'https://github.com',
      primaryLanguage: 'C#',
      stars: 0,
      forks: 0,
      githubUpdatedAt: '2026-07-15T18:00:00Z'
    }
  ]
};