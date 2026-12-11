import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { beforeEach, describe, expect, it } from 'vitest';
import { App } from './app';
import { AuthService } from './services/auth.service';

// test du composant principal (barre de navigation)
describe('App', () => {
  beforeEach(async () => {
    localStorage.clear();
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideRouter([]), provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(App);
    expect(fixture.componentInstance).toBeTruthy();
  });

  it('should display the title and the login button when disconnected', async () => {
    // Arrange & Act
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();

    // Assert
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('.titre')?.textContent).toContain('Open Data Polytech 2026');
    expect(compiled.querySelector('a[title="Se connecter"]')).not.toBeNull();
  });

  it('should display the name of the connected user', async () => {
    // Arrange
    TestBed.inject(AuthService).currentUser.set({ id: 1, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' });
    // Act
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();
    // Assert
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('.connecte')?.textContent).toContain('Jean Dupont');
    expect(compiled.querySelector('button[title="Se déconnecter"]')).not.toBeNull();
  });
});
