import { faAngular, faGithub, faJava } from "@fortawesome/free-brands-svg-icons";
import { Technology } from "../../shared/models/technology.model";

export const TECHNOLOGIES: Technology[] = [
  {
    name: 'Angular',
    url: 'https://angular.dev',
    icon: faAngular
  },
  {
    name: 'TypeScript',
    url: 'https://www.typescriptlang.org',
    imageUrl: '/icons/typescript.svg'
  },
  {
    name: 'Tailwind CSS',
    url: 'https://tailwindcss.com',
    imageUrl: '/icons/tailwind-css.svg'
  },
  {
    name: 'DaisyUI',
    url: 'https://daisyui.com',
    imageUrl: '/icons/daisyui.svg'
  },
  {
    name: 'Java',
    url: 'https://dev.java',
    icon: faJava
  },
  {
    name: 'Spring Boot',
    url: 'https://spring.io/projects/spring-boot',
    imageUrl: '/icons/spring-boot.svg'
  },
  {
    name: 'Spring Security',
    url: 'https://spring.io/projects/spring-security',
    imageUrl: '/icons/spring-security.svg'
    },
  {
    name: 'Spring Data JPA / Hibernate',
    url: 'https://spring.io/projects/spring-data-jpa',
    imageUrl: '/icons/hibernate.svg'
  },
  {
    name: 'PostgreSQL',
    url: 'https://www.postgresql.org',
    imageUrl: '/icons/postgresql.svg'
  },
  {
    name: 'GitHub OAuth & REST API',
    url: 'https://docs.github.com/en/rest',
    icon: faGithub
  }
];