import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Boite } from '../models/boite.model';

// Service pour les boites (BoiteController), meme principe que UtilisateurService
@Injectable({
  providedIn: 'root'
})
export class BoiteService {
  private apiUrl = '/api/boites';
  private http = inject(HttpClient);

  getBoites(): Observable<Boite[]> {
    return this.http.get<Boite[]>(this.apiUrl);
  }

  getBoite(id: number): Observable<Boite> {
    return this.http.get<Boite>(`${this.apiUrl}/${id}`);
  }

  // Omit<Boite, 'id'> : on envoie tout sauf l'id (c'est la base qui le met)
  createBoite(boite: Omit<Boite, 'id'>): Observable<Boite> {
    return this.http.post<Boite>(this.apiUrl, boite);
  }

  updateBoite(id: number, boite: Boite): Observable<Boite> {
    return this.http.put<Boite>(`${this.apiUrl}/${id}`, boite);
  }

  // attention le back renvoie 409 si la boite a encore des reservations
  deleteBoite(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
