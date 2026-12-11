import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSnackBar } from '@angular/material/snack-bar';
import { BoiteService } from '../../services/boite.service';
import { Boite } from '../../models/boite.model';
import { Erreur } from '../../models/erreur.model';

// Formulaire de creation ET de modification d'une boite
// /boites/nouvelle -> creation, /boites/12 -> modification de la boite 12
@Component({
  selector: 'app-boite-form',
  imports: [ReactiveFormsModule, RouterLink, MatFormFieldModule, MatInputModule, MatButtonModule],
  templateUrl: './boite-form.html',
  styleUrl: './boite-form.css'
})
export class BoiteForm implements OnInit {
  private fb = inject(FormBuilder);
  private boiteService = inject(BoiteService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private snackBar = inject(MatSnackBar);

  // null = creation, sinon id de la boite qu'on modifie
  boiteId = signal<number | null>(null);

  // formulaire reactif comme dans le CM2 (FormBuilder + Validators)
  boiteForm = this.fb.group({
    nom: ['', Validators.required],
    description: [''],
    quantite: [0, [Validators.required, Validators.min(0)]],
    latitude: [null as number | null, [Validators.required, Validators.min(-90), Validators.max(90)]],
    longitude: [null as number | null, [Validators.required, Validators.min(-180), Validators.max(180)]]
  });

  ngOnInit(): void {
    // si y a un id dans l'url on est en modification, on pre-remplit le formulaire
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.boiteId.set(Number(id));
      this.boiteService.getBoite(Number(id)).subscribe({
        next: (boite) =>
          this.boiteForm.patchValue({
            nom: boite.nom,
            description: boite.description ?? '',
            quantite: boite.quantite,
            latitude: boite.latitude ? Number(boite.latitude) : null,
            longitude: boite.longitude ? Number(boite.longitude) : null
          }),
        error: (err: HttpErrorResponse) => this.afficherErreur(err)
      });
    }
  }

  onSubmit(): void {
    if (this.boiteForm.invalid) {
      return;
    }
    const valeurs = this.boiteForm.getRawValue();
    // le back stocke les coordonnees en varchar donc on les renvoie en string
    const boite: Omit<Boite, 'id'> = {
      nom: valeurs.nom ?? '',
      description: valeurs.description || null,
      quantite: valeurs.quantite ?? 0,
      latitude: String(valeurs.latitude),
      longitude: String(valeurs.longitude)
    };

    const id = this.boiteId();
    const requete = id ? this.boiteService.updateBoite(id, { id, ...boite }) : this.boiteService.createBoite(boite);
    requete.subscribe({
      next: () => {
        this.snackBar.open(id ? 'Boite modifiée' : 'Boite créée', 'OK', { duration: 3000 });
        this.router.navigate(['/boites']);
      },
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  private afficherErreur(err: HttpErrorResponse): void {
    const erreur = err.error as Erreur | null;
    this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
  }
}
