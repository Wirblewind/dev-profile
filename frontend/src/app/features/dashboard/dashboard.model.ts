export interface LanguageSummary {
    language: String,
    repositoryCount: number
}

export interface DashboardSummary {
    repositoryCount: number,
    totalStars: number,
    totalForks: number,
    topLanguages: LanguageSummary[],
}