import { Component, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { AuthService } from '../../services/auth.service';
import { Erreur } from '../../models/erreur.model';

// Page de connexion (TP3 : envoyer username + password au back pour s'authentifier)
@Component({
  selector: 'app-connexion',
  imports: [ReactiveFormsModule, RouterLink, MatCardModule, MatFormFieldModule, MatInputModule, MatButtonModule],
  templateUrl: './connexion.html',
  styleUrl: './connexion.css'
})
export class Connexion {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  errorMessage = signal('');
  // true si on arrive ici parce que le guard nous a bloque
  redirige = this.route.snapshot.queryParamMap.has('returnUrl');

  loginForm = this.fb.group({
    username: ['', Validators.required],
    password: ['', Validators.required]
  });

  onSubmit(): void {
    if (this.loginForm.invalid) {
      return;
    }
    this.errorMessage.set('');
    const v = this.loginForm.getRawValue();
    this.authService.login({ username: v.username ?? '', password: v.password ?? '' }).subscribe({
      next: () => {
        // on retourne sur la page demandee avant la connexion, sinon sur la liste
        const returnUrl = this.route.snapshot.queryParamMap.get('returnUrl') ?? '/boites';
        this.router.navigateByUrl(returnUrl);
      },
      // 401 si mauvais identifiants
      error: (err: HttpErrorResponse) => {
        const erreur = err.error as Erreur | null;
        this.errorMessage.set(erreur?.message ?? 'Connexion impossible, le back tourne ?');
      }
    });
  }
}
