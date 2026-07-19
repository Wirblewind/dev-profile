import { Routes } from '@angular/router';
import { AuthorizedComponent } from './features/login/authorized.component';
import { HomeComponent } from './features/home/home.component';

export const routes: Routes = [
    {
        path: '',
        redirectTo: '/home',
        pathMatch: 'full'
    },
    {
        path: 'home',
        component: HomeComponent
    },
    {
        path: 'authorized',
        component: AuthorizedComponent
    }
];
