import { Injectable, signal } from "@angular/core";

@Injectable({
  providedIn: 'root'
})
export class LoadingService {
    private loadingSignal = signal(false);
    private loadingMessageSignal = signal('');

    public loading = this.loadingSignal.asReadonly();
    public loadingMessage = this.loadingMessageSignal.asReadonly();

    public showSpinner(message: string): void {
        this.loadingMessageSignal.set(message);
        this.loadingSignal.set(true);
    }

    public hideSpinner(): void {
        this.loadingSignal.set(false);
        this.loadingMessageSignal.set('');
    }
}