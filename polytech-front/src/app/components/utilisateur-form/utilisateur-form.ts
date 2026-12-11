import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSnackBar } from '@angular/material/snack-bar';
import { UtilisateurService } from '../../services/utilisateur.service';
import { Erreur } from '../../models/erreur.model';
import { AuthService } from '../../services/auth.service';

// Formulaire creation / modification d'un utilisateur
// le password est demande seulement a la creation (le PUT du back le prend pas)
@Component({
  selector: 'app-utilisateur-form',
  imports: [ReactiveFormsModule, RouterLink, MatFormFieldModule, MatInputModule, MatButtonModule],
  templateUrl: './utilisateur-form.html',
  styleUrl: './utilisateur-form.css'
})
export class UtilisateurForm implements OnInit {
  private fb = inject(FormBuilder);
  private utilisateurService = inject(UtilisateurService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private snackBar = inject(MatSnackBar);
  protected authService = inject(AuthService);

  utilisateurId = signal<number | null>(null);

  // memes regles que les @NotBlank / @Email / @Size du back
  utilisateurForm = this.fb.group({
    nom: ['', Validators.required],
    prenom: ['', Validators.required],
    mail: ['', [Validators.required, Validators.email]],
    username: ['', Validators.required],
    password: ['', [Validators.required, Validators.minLength(4)]]
  });

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.utilisateurId.set(Number(id));
      // en modif on desactive le password, un champ desactive compte pas dans la validation
      this.utilisateurForm.controls.password.disable();
      this.utilisateurService.getUtilisateur(Number(id)).subscribe({
        next: (utilisateur) => this.utilisateurForm.patchValue(utilisateur),
        error: (err: HttpErrorResponse) => this.afficherErreur(err)
      });
    }
  }

  onSubmit(): void {
    if (this.utilisateurForm.invalid) {
      return;
    }
    const v = this.utilisateurForm.getRawValue();
    const utilisateur = {
      nom: v.nom ?? '',
      prenom: v.prenom ?? '',
      mail: v.mail ?? '',
      username: v.username ?? ''
    };

    const id = this.utilisateurId();
    const requete = id
      ? this.utilisateurService.updateUtilisateur(id, { id, ...utilisateur })
      : this.utilisateurService.createUtilisateur({ ...utilisateur, password: v.password ?? '' });
    requete.subscribe({
      next: () => {
        this.snackBar.open(id ? 'Utilisateur modifié' : 'Utilisateur créé', 'OK', { duration: 3000 });
        // si on etait pas connecte c'est une inscription, donc on va se connecter
        this.router.navigate([this.authService.isAuthenticated() ? '/utilisateurs' : '/connexion']);
      },
      // ex : 400 si le mail ou le username est deja pris
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  private afficherErreur(err: HttpErrorResponse): void {
    const erreur = err.error as Erreur | null;
    this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
  }
}
