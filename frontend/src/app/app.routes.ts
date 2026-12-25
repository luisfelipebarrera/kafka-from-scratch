import { Routes } from '@angular/router';
import { sessionGuard } from './core/guards/session-guard';

export const routes: Routes = [
    {
        path: '',
        loadComponent: () =>
            import('./features/landing/landing').then((m) => m.LandingComponent)
    },
    {
        path: 'onboarding',
        loadComponent: () =>
            import('./features/onboarding/onboarding.component').then((m) => m.OnboardingComponent)
    },
    {
        path: 'chat',
        canActivate: [sessionGuard],
        loadComponent: () =>
            import('./features/chat/chat.component').then((m) => m.ChatComponent)
    },
    {
        path: '**',
        redirectTo: ''
    }
];
