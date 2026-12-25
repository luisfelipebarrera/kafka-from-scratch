import { Injectable, NgZone, inject } from "@angular/core";
import { Observable } from "rxjs";

@Injectable({ providedIn: 'root' })
export class SseService {
    private zone = inject(NgZone);

    streamTokens(url: string): Observable<string> {
        return new Observable<string>(observer => {
            const eventSource = new EventSource(url);

            eventSource.onmessage = (event) => {
                this.zone.run(() => {
                    if (event.data === '[DONE]') {
                        eventSource.close();
                        observer.complete();
                    } else {
                        observer.next(event.data);
                    }
                });
            };

            eventSource.onerror = (error) => {
                this.zone.run(() => {
                    if (eventSource.readyState === EventSource.CLOSED) {
                        observer.complete();
                    } else {
                        observer.error(error);
                    }
                    eventSource.close();
                });
            };

            return () => {
                eventSource.close();
            };
        });
    }
}
