import { HttpClient } from "@angular/common/http";
import { Component, OnInit, inject, signal } from "@angular/core";
import { FormsModule } from "@angular/forms";
import { SseService } from "../../core/services/sse.service";
import { ChatMessage, ChatSession, User } from "../../core/models";
import { timestamp } from "rxjs";

@Component({
    selector: 'app-chat',
    standalone: true,
    imports: [FormsModule],
    templateUrl: './chat.component.html',
    styleUrls: ['./chat.component.css']
})
export class ChatComponent implements OnInit {

    private http = inject(HttpClient);
    private sseService = inject(SseService);
    private readonly API_URL = 'http://localhost:8080/api/v1';

    user = signal<User | null>(null);
    chatHistory = signal<ChatSession[]>([]);
    activeChatId = signal<string>('new-session');
    messages = signal<ChatMessage[]>([]);
    isGenerating = signal(false);
    promptText = '';

    ngOnInit(): void {
        const stored = localStorage.getItem('chat_user');
        if (stored) {
            this.user.set(JSON.parse(stored));
            this.loadHistory();
        }
    }

    // UC-03: List chat history
    loadHistory() {
        const email = this.user()?.email;
        this.http.get<ChatSession[]>(`${this.API_URL}/chats?email=${email}`)
            .subscribe(sessions => this.chatHistory.set(sessions));
    }

    selectChat(session: ChatSession) {
        this.activeChatId.set(session.id);
        this.messages.set(session.messages);
    }

    createNewChat() {
        this.activeChatId.set(crypto.randomUUID());
        this.messages.set([]);
    }

    // UC-04 and UC-05: Send Prompt -> 202 Accepted -> Subscribe to SSE
    sendPrompt() {
        if (!this.promptText.trim() || this.isGenerating()) return;

        const currentPrompt = this.promptText;
        this.promptText = '';
        this.isGenerating.set(true);

        this.messages.update(msgs => [
            ...msgs,
            {
                role: 'user',
                content: currentPrompt,
                timestamp: new Date()
            },
            {
                role: 'assistant',
                content: '',
                timestamp: new Date(),
                isStreaming: true
            }
        ]);

        const payload = {
            chatId: this.activeChatId(),
            userEmail: this.user()?.email,
            model: this.user()?.defaultAiModel,
            prompt: currentPrompt
        }

        this.http.post(`${this.API_URL}/chats/messages`, payload, {
            observe: 'response'
        }).subscribe({
            next: (response) => {
                if (response.status === 202) {
                    this.listenToStream(this.activeChatId());
                }
            },
            error: () => this.isGenerating.set(false)
        });
    }

    private listenToStream(chatId: string) {

        const streamUrl = `${this.API_URL}/chats/${chatId}/stream`;

        this.sseService.streamTokens(streamUrl).subscribe({
            next: (token) => {
                this.messages.update(msgs => {
                    const updated = [...msgs];
                    const lastIndex = updated.length - 1;
                    updated[lastIndex] = {
                        ...updated[lastIndex],
                        content: updated[lastIndex].content + token
                    };
                    return updated;
                });
            },
            complete: () => {
                this.isGenerating.set(false);
                this.loadHistory();
            },
            error: () => {
                this.isGenerating.set(false);
            }
        });
    }

}