
import { Component, inject, signal } from "@angular/core";
import { HttpClient, HttpErrorResponse, HttpParams } from "@angular/common/http";
import { FormsModule } from "@angular/forms";
import { Router } from "@angular/router";
import { AiModel, User, UserPayload } from '../../core/models';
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
    firstName = '';
    lastName = '';
    selectedAiModel = signal<string>('');

    isNewUser = signal(false);
    loading = signal(false);
    availableAiModels = signal<string[]>([]);

    private loadModels() {
        this.http.get<ApiResponse<string[]>>(`${this.API_URL}/models`).subscribe({

            next: (res) => {
                const models = res.data ?? [];
                this.availableAiModels.set(models);
                if (models.length > 0) this.selectedAiModel.set(models[0]);
            },
            error: (err) => console.error('Error loading Ollama models:', err)
        });
    }

    checkEmail() {

        if (!this.email.trim()) return;
        this.loading.set(true);

        const params = new HttpParams().set('email', this.email.trim());

        this.http.get<ApiResponse<User>>(`${this.API_URL}/users/by-email`, { params }).subscribe({
            next: (res) => {
                this.loading.set(false);
                if (res.data) {
                    this.saveSessionAndNavigate(res.data);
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

    registerUser(): void {
        this.loading.set(true);
        const payload: UserPayload = {
            firstName: this.firstName.trim(),
            lastName: this.lastName.trim(),
            email: this.email.trim(),
            defaultAiModel: this.selectedAiModel()
        }

        this.http.post<ApiResponse<UserPayload>>(`${this.API_URL}/users`, payload).subscribe({
            next: (res) => {
                this.loading.set(false);
                const user = 'data' in res ? res.data : res;
                this.saveSessionAndNavigate(user)
            },
            error: () => this.loading.set(false)
        });
    }

    resetEmail(): void {
        this.isNewUser.set(false);
        this.firstName = '';
        this.lastName = '';
    }

    private saveSessionAndNavigate(user: UserPayload) {
        localStorage.setItem('chat_user', JSON.stringify(user));
        this.router.navigate(['/chat']);
    }

}