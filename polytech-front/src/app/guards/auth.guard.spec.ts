import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ActivatedRouteSnapshot, RouterStateSnapshot, UrlTree, provideRouter } from '@angular/router';
import { beforeEach, describe, expect, it } from 'vitest';
import { authGuard } from './auth.guard';
import { AuthService } from '../services/auth.service';

describe('authGuard', () => {
  // le guard est une fonction, il faut l'appeler dans un contexte d'injection
  const lancerGuard = (url: string) =>
    TestBed.runInInjectionContext(() => authGuard({} as ActivatedRouteSnapshot, { url } as RouterStateSnapshot));

  beforeEach(() => {
    localStorage.clear();
    TestBed.configureTestingModule({
      providers: [provideRouter([]), provideHttpClient(), provideHttpClientTesting()]
    });
  });

  it('should redirect to /connexion when not connected', () => {
    const resultat = lancerGuard('/reservations') as UrlTree;
    expect(resultat.toString()).toBe('/connexion?returnUrl=%2Freservations');
  });

  it('should let the user pass when connected', () => {
    TestBed.inject(AuthService).currentUser.set({ id: 1, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' });
    expect(lancerGuard('/reservations')).toBe(true);
  });
});
