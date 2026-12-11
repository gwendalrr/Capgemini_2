import { Component, inject, signal } from '@angular/core';
import { UserService } from './services/user.service';
import { User } from './models/user.model';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  private readonly userService = inject(UserService);

  protected readonly title = signal('Mon super TP');
  protected readonly users = signal<User[]>([]);
  protected readonly errorMessage = signal<string>('');

  protected loadUsers(): void {
    this.errorMessage.set('');
    this.userService.getUsers().subscribe({
      next: (data) => {
        this.users.set(data);
      },
      error: () => {
        this.errorMessage.set('Impossible de joindre /api/users (vérifie que le back tourne sur le port 8080).');
      }
    });
  }
}
