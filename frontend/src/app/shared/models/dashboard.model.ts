export interface LanguageSummary {
    language: String,
    repositoryCount: number
}

export interface RecentRepositorySummary {
    id: string;
    name: string;
    fullName: string;
    htmlUrl: string;
    primaryLanguage: string | null;
    stars: number;
    forks: number;
    githubUpdatedAt: string;
}

export interface DashboardSummary {
    repositoryCount: number;
    totalStars: number;
    totalForks: number;
    topLanguages: LanguageSummary[];
    recentRepositories: RecentRepositorySummary[];
}