
import { Component, inject, signal } from "@angular/core";
import { HttpClient, HttpErrorResponse, HttpParams } from "@angular/common/http";
import { FormsModule } from "@angular/forms";
import { Router } from "@angular/router";
import { User, AiModel } from '../../core/models';
import { Onboarding } from "./onboarding";
import { ApiResponse } from "../../core/models/api-response.model";

@Component({
    selector: 'app-onboarding',
    standalone: true,
    imports: [FormsModule],
    templateUrl: './onboarding.component.html',
    styleUrls: ['./onboarding.component.css']
})
export class OnboardingComponent {
    private http = inject(HttpClient);
    private router = inject(Router);
    private readonly API_URL = 'http://localhost:8080/api/v1';

    email = '';
    name = '';
    lastName = '';
    selectedAiModel = 'llama3';

    isNewUser = signal(false);
    loading = signal(false);
    availableAiModels = signal<AiModel[]>([]);

    private loadModels() {
        this.http.get<AiModel[]>(`${this.API_URL}/models`).subscribe({

            next: (models) => {
                this.availableAiModels.set(models);
                if (models.length > 0) this.selectedAiModel = models[0].name;
            },
            error: (err) => console.error('Error loading Ollama models:', err)
        });
    }

    checkEmail() {

        if (!this.email.trim()) return;
        this.loading.set(true);

        const params = new HttpParams().set('email', this.email.trim());

        this.http.get<ApiResponse<User>>(`${this.API_URL}/users/by-email`, { params }).subscribe({
            next: (response) => {
                this.loading.set(false);
                if (response.data) {
                    this.saveSessionAndNavigate(response.data);
                }
            },
            error: (err: HttpErrorResponse) => {
                this.loading.set(false);
                if (err.status === 404) {
                    this.isNewUser.set(true);
                    this.loadModels();
                }
            }
        });
    }

    registerUser() {
        this.loading.set(true);
        const payload: User = {
            email: this.email.trim(),
            name: this.name,
            lastName: this.lastName,
            defaultAiModel: this.selectedAiModel
        }

        this.http.post<User>(`${this.API_URL}/users`, payload).subscribe({
            next: (user) => this.saveSessionAndNavigate(user),
            error: () => this.loading.set(false)
        });
    }

    private saveSessionAndNavigate(user: User) {
        localStorage.setItem('chat_user', JSON.stringify(user));
        this.router.navigate(['/chat']);
    }

}