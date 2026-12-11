import { Component, inject, signal } from '@angular/core';
import { Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { AuthService } from './services/auth.service';

// Composant principal : la barre de navigation + le router-outlet
// les pages sont dans components/ et sont chargees par le routeur (app.routes.ts)
@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive, MatToolbarModule, MatButtonModule, MatIconModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  // protected pour pouvoir l'utiliser dans le html
  protected authService = inject(AuthService);
  private router = inject(Router);

  title = signal('Open Data Polytech 2026');

  deconnexion(): void {
    this.authService.logout();
    this.router.navigate(['/connexion']);
  }
}
