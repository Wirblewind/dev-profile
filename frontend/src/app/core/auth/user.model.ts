export interface User {
  id: string;
  githubId: number;
  login: string;
  avatarUrl: string;
  name: string | null;
  company: string | null;
  location: string | null;
  bio: string | null;
  blog: string | null;
  email: string | null;
}