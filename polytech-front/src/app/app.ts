import { Component, inject, signal } from '@angular/core';
import { UtilisateurService } from './services/utilisateur.service';
import { Utilisateur } from './models/utilisateur.model';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  // on utilise le service des utilisateurs (UserService n'existait pas)
  private readonly utilisateurService = inject(UtilisateurService);

  protected readonly title = signal('Mon super TP');
  protected readonly utilisateurs = signal<Utilisateur[]>([]);
  protected readonly errorMessage = signal<string>('');

  // appelle GET /api/utilisateurs via le proxy pour tester la connexion avec le back
  protected loadUtilisateurs(): void {
    this.errorMessage.set('');
    this.utilisateurService.getAll().subscribe({
      next: (data) => {
        this.utilisateurs.set(data);
      },
      error: () => {
        this.errorMessage.set('Impossible de joindre /api/utilisateurs (vérifie que le back tourne sur le port 8080).');
      }
    });
  }
}
