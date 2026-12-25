import { Component, inject, signal } from "@angular/core";
import { Router } from "@angular/router";

interface TechBadge {
    name: string;
    role: string;
}

@Component({
    selector: 'app-landing',
    standalone: true,
    templateUrl: './landing.html',
    styleUrl: './landing.css'
})
export class LandingComponent {

    private readonly router = inject(Router);

    protected readonly techStack = signal<TechBadge[]>([
        { name: 'Apache Kafka', role: 'Event-Driven Decouplin' },
        { name: 'Spring WebFlux', role: 'Non-Blocking Reactive Core' },
        { name: 'Ollama Local LLMs', role: 'Token Streaming Inference' },
        { name: 'Angular Signals + SSE', role: 'Real-Time UI Updates' }
    ]);

    startFlow(): void {
        this.router.navigate(['/onboarding']);
    }
}