import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Utilisateur, UtilisateurCreation } from '../models/utilisateur.model';

// Service qui appelle l'API des utilisateurs (UtilisateurController du back)
// chaque methode renvoie un Observable, la requete part seulement quand on fait .subscribe()
@Injectable({
  providedIn: 'root' // une seule instance pour toute l'appli
})
export class UtilisateurService {
  // on met /api et le proxy (proxy.conf.json) redirige vers localhost:8080
  private apiUrl = '/api/utilisateurs';
  private http = inject(HttpClient);

  getUtilisateurs(): Observable<Utilisateur[]> {
    return this.http.get<Utilisateur[]>(this.apiUrl);
  }

  getUtilisateur(id: number): Observable<Utilisateur> {
    return this.http.get<Utilisateur>(`${this.apiUrl}/${id}`);
  }

  createUtilisateur(utilisateur: UtilisateurCreation): Observable<Utilisateur> {
    return this.http.post<Utilisateur>(this.apiUrl, utilisateur);
  }

  updateUtilisateur(id: number, utilisateur: Utilisateur): Observable<Utilisateur> {
    return this.http.put<Utilisateur>(`${this.apiUrl}/${id}`, utilisateur);
  }

  // le back renvoie 204 donc rien dans la reponse
  deleteUtilisateur(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
