import { Component, effect, inject, input, output } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { AbstractControl, FormBuilder, ReactiveFormsModule, ValidationErrors, ValidatorFn, Validators } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ReservationService } from '../../services/reservation.service';
import { Reservation } from '../../models/reservation.model';
import { Boite } from '../../models/boite.model';
import { Erreur } from '../../models/erreur.model';

// validateur perso : la date de fin doit etre apres la date de debut (meme regle que le back)
// les dates sont au format "2026-12-03T10:00" donc on peut les comparer comme des strings
const datesValides: ValidatorFn = (groupe: AbstractControl): ValidationErrors | null => {
  const debut = groupe.get('dateDebut')?.value;
  const fin = groupe.get('dateFin')?.value;
  return debut && fin && fin < debut ? { datesInvalides: true } : null;
};

// Composant enfant : formulaire pour creer ou modifier une reservation
@Component({
  selector: 'app-reservation-form',
  imports: [ReactiveFormsModule, MatFormFieldModule, MatInputModule, MatSelectModule, MatButtonModule],
  templateUrl: './reservation-form.html',
  styleUrl: './reservation-form.css'
})
export class ReservationForm {
  private fb = inject(FormBuilder);
  private reservationService = inject(ReservationService);
  private snackBar = inject(MatSnackBar);

  utilisateurId = input.required<number>();
  boites = input.required<Boite[]>();
  reservation = input<Reservation | null>(null); // null = creation
  enregistre = output<void>();
  annule = output<void>();

  reservationForm = this.fb.group(
    {
      boiteId: [null as number | null, Validators.required],
      reservation: [1, [Validators.required, Validators.min(1)]],
      dateDebut: ['', Validators.required],
      dateFin: ['', Validators.required]
    },
    { validators: datesValides }
  );

  constructor() {
    // si le parent nous donne une reservation on pre-remplit le formulaire, sinon on le vide
    effect(() => {
      const r = this.reservation();
      if (r) {
        this.reservationForm.setValue({
          boiteId: r.boiteId,
          reservation: r.reservation,
          // l'input datetime-local veut "2026-12-03T10:00" (sans les secondes)
          dateDebut: r.dateDebut.slice(0, 16),
          dateFin: r.dateFin.slice(0, 16)
        });
      } else {
        this.reservationForm.reset({ boiteId: null, reservation: 1, dateDebut: '', dateFin: '' });
      }
    });
  }

  onSubmit(): void {
    if (this.reservationForm.invalid) {
      return;
    }
    const v = this.reservationForm.getRawValue();
    const donnees: Omit<Reservation, 'id'> = {
      utilisateurId: this.utilisateurId(),
      boiteId: v.boiteId ?? 0,
      reservation: v.reservation ?? 1,
      dateDebut: v.dateDebut ?? '',
      dateFin: v.dateFin ?? ''
    };

    const r = this.reservation();
    const requete = r
      ? this.reservationService.updateReservation(r.id, { id: r.id, ...donnees })
      : this.reservationService.createReservation(donnees);
    requete.subscribe({
      // c'est le parent qui recharge la liste
      next: () => this.enregistre.emit(),
      error: (err: HttpErrorResponse) => {
        const erreur = err.error as Erreur | null;
        this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
      }
    });
  }
}
