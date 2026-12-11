import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { MatButtonModule } from '@angular/material/button';
import { UtilisateurService } from './services/utilisateur.service';
import { Utilisateur } from './models/utilisateur.model';
import { Erreur } from './models/erreur.model';

// Composant principal. Pour le TP1 il sert juste a verifier que le front arrive a parler au back
// (les vrais tableaux et formulaires c'est pour le TP2)
@Component({
  selector: 'app-root',
  imports: [MatButtonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  private utilisateurService = inject(UtilisateurService);

  // des signals pour ce qu'on affiche (CM2)
  title = signal('Projet CRUD');
  utilisateurs = signal<Utilisateur[]>([]);
  isLoading = signal(false);
  errorMessage = signal('');

  // appele une fois quand le composant est cree
  ngOnInit(): void {
    this.refresh();
  }

  // GET /api/utilisateurs, on gere next et error comme dans le cours sur les Observables
  refresh(): void {
    this.isLoading.set(true);
    this.errorMessage.set('');
    this.utilisateurService.getUtilisateurs().subscribe({
      next: (data) => {
        this.utilisateurs.set(data);
        this.isLoading.set(false);
      },
      error: (err: HttpErrorResponse) => {
        // si le back a renvoye un ErreurDTO on prend son message, sinon c'est surement que le back est eteint
        const erreur = err.error as Erreur | null;
        this.errorMessage.set(erreur?.message ?? 'Impossible de joindre le back, il tourne bien sur le port 8080 ?');
        this.isLoading.set(false);
      }
    });
  }
}
