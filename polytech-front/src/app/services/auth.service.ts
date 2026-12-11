import { Injectable, computed, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { Utilisateur } from '../models/utilisateur.model';
import { Login } from '../models/login.model';

// cle utilisee dans le localStorage du navigateur
const CLE_UTILISATEUR = 'utilisateurConnecte';

// Service de connexion (slide "Authentication Service" du CM2)
// on garde l'utilisateur connecte dans un signal, et aussi dans le localStorage
// pour pas etre deconnecte quand on fait F5
@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = '/api/auth';
  private http = inject(HttpClient);

  currentUser = signal<Utilisateur | null>(this.lireUtilisateurSauvegarde());
  // computed : se recalcule tout seul quand currentUser change
  isAuthenticated = computed(() => this.currentUser() !== null);

  // POST /api/auth/login, le tap permet de faire quelque chose avec la reponse sans la modifier
  login(login: Login): Observable<Utilisateur> {
    return this.http.post<Utilisateur>(`${this.apiUrl}/login`, login).pipe(
      tap((utilisateur) => {
        this.currentUser.set(utilisateur);
        localStorage.setItem(CLE_UTILISATEUR, JSON.stringify(utilisateur));
      })
    );
  }

  logout(): void {
    this.currentUser.set(null);
    localStorage.removeItem(CLE_UTILISATEUR);
  }

  private lireUtilisateurSauvegarde(): Utilisateur | null {
    const texte = localStorage.getItem(CLE_UTILISATEUR);
    return texte ? (JSON.parse(texte) as Utilisateur) : null;
  }
}
