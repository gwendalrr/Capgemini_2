import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Reservation } from '../models/reservation.model';

// Service pour les reservations (ReservationController)
@Injectable({
  providedIn: 'root'
})
export class ReservationService {
  private apiUrl = '/api/reservations';
  private http = inject(HttpClient);

  getReservations(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(this.apiUrl);
  }

  getReservation(id: number): Observable<Reservation> {
    return this.http.get<Reservation>(`${this.apiUrl}/${id}`);
  }

  // les reservations d'un seul utilisateur, ca servira pour le TP2
  // (l'url est cote UtilisateurController : /api/utilisateurs/{id}/reservations)
  getReservationsByUtilisateur(utilisateurId: number): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(`/api/utilisateurs/${utilisateurId}/reservations`);
  }

  // le back renvoie 400 si les dates sont pas coherentes
  createReservation(reservation: Omit<Reservation, 'id'>): Observable<Reservation> {
    return this.http.post<Reservation>(this.apiUrl, reservation);
  }

  updateReservation(id: number, reservation: Reservation): Observable<Reservation> {
    return this.http.put<Reservation>(`${this.apiUrl}/${id}`, reservation);
  }

  deleteReservation(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
