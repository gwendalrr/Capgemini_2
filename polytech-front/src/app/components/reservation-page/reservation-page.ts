import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar } from '@angular/material/snack-bar';
import { UtilisateurService } from '../../services/utilisateur.service';
import { BoiteService } from '../../services/boite.service';
import { ReservationService } from '../../services/reservation.service';
import { Utilisateur } from '../../models/utilisateur.model';
import { Boite } from '../../models/boite.model';
import { Reservation } from '../../models/reservation.model';
import { Erreur } from '../../models/erreur.model';
import { ReservationList } from '../reservation-list/reservation-list';
import { ReservationForm } from '../reservation-form/reservation-form';

// Page "Reservations" (composant parent)
// 1. on choisit un utilisateur dans une liste deroulante
// 2. on affiche ses reservations avec le composant enfant ReservationList
// 3. le composant enfant ReservationForm sert a creer / modifier
// les enfants recoivent les donnees en input et previennent le parent avec des output
@Component({
  selector: 'app-reservation-page',
  imports: [MatFormFieldModule, MatSelectModule, MatButtonModule, MatIconModule, ReservationList, ReservationForm],
  templateUrl: './reservation-page.html',
  styleUrl: './reservation-page.css'
})
export class ReservationPage implements OnInit {
  private utilisateurService = inject(UtilisateurService);
  private boiteService = inject(BoiteService);
  private reservationService = inject(ReservationService);
  private snackBar = inject(MatSnackBar);

  utilisateurs = signal<Utilisateur[]>([]);
  boites = signal<Boite[]>([]);
  utilisateurChoisi = signal<Utilisateur | null>(null);
  reservations = signal<Reservation[]>([]);

  // formulaire affiche ou pas + reservation qu'on modifie (null = creation)
  afficherFormulaire = signal(false);
  reservationAModifier = signal<Reservation | null>(null);

  ngOnInit(): void {
    this.utilisateurService.getUtilisateurs().subscribe({
      next: (utilisateurs) => this.utilisateurs.set(utilisateurs),
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
    // les boites servent pour afficher le nom du lieu et pour la liste deroulante du formulaire
    this.boiteService.getBoites().subscribe({
      next: (boites) => this.boites.set(boites),
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  choisirUtilisateur(utilisateur: Utilisateur): void {
    this.utilisateurChoisi.set(utilisateur);
    this.fermerFormulaire();
    this.chargerReservations();
  }

  chargerReservations(): void {
    const utilisateur = this.utilisateurChoisi();
    if (!utilisateur) {
      return;
    }
    this.reservationService.getReservationsByUtilisateur(utilisateur.id).subscribe({
      next: (reservations) => this.reservations.set(reservations),
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  ajouter(): void {
    this.reservationAModifier.set(null);
    this.afficherFormulaire.set(true);
  }

  // appele par l'output (modifier) de ReservationList
  modifier(reservation: Reservation): void {
    this.reservationAModifier.set(reservation);
    this.afficherFormulaire.set(true);
  }

  // appele par l'output (supprimer) de ReservationList
  supprimer(reservation: Reservation): void {
    if (!confirm('Supprimer cette réservation ?')) {
      return;
    }
    this.reservationService.deleteReservation(reservation.id).subscribe({
      next: () => {
        this.snackBar.open('Réservation supprimée', 'OK', { duration: 3000 });
        this.chargerReservations();
      },
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  // appele par l'output (enregistre) de ReservationForm
  onEnregistre(): void {
    this.snackBar.open('Réservation enregistrée', 'OK', { duration: 3000 });
    this.fermerFormulaire();
    this.chargerReservations();
  }

  fermerFormulaire(): void {
    this.afficherFormulaire.set(false);
    this.reservationAModifier.set(null);
  }

  private afficherErreur(err: HttpErrorResponse): void {
    const erreur = err.error as Erreur | null;
    this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
  }
}
