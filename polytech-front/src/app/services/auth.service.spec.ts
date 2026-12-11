import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { AuthService } from './auth.service';
import { Utilisateur } from '../models/utilisateur.model';

// test du service comme dans le CM4 (HttpTestingController)
describe('AuthService', () => {
  let service: AuthService;
  let httpMock: HttpTestingController;
  const jean: Utilisateur = { id: 1, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' };

  beforeEach(() => {
    localStorage.clear();
    TestBed.configureTestingModule({
      providers: [AuthService, provideHttpClient(), provideHttpClientTesting()]
    });
    service = TestBed.inject(AuthService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should be disconnected at the start', () => {
    expect(service.isAuthenticated()).toBe(false);
  });

  it('should POST the login and keep the user', () => {
    // Act
    service.login({ username: 'jdupont', password: 'test1234' }).subscribe();
    const req = httpMock.expectOne('/api/auth/login');
    req.flush(jean);

    // Assert
    expect(req.request.method).toBe('POST');
    expect(service.isAuthenticated()).toBe(true);
    expect(service.currentUser()?.mail).toBe('jean@test.fr');
    expect(localStorage.getItem('utilisateurConnecte')).not.toBeNull();
  });

  it('should stay disconnected when the back says 401', () => {
    service.login({ username: 'jdupont', password: 'faux' }).subscribe({ error: () => {} });
    httpMock
      .expectOne('/api/auth/login')
      .flush({ message: 'Username ou mot de passe incorrect' }, { status: 401, statusText: 'Unauthorized' });

    expect(service.isAuthenticated()).toBe(false);
  });

  it('should forget the user on logout', () => {
    service.login({ username: 'jdupont', password: 'test1234' }).subscribe();
    httpMock.expectOne('/api/auth/login').flush(jean);

    service.logout();

    expect(service.isAuthenticated()).toBe(false);
    expect(localStorage.getItem('utilisateurConnecte')).toBeNull();
  });
});
