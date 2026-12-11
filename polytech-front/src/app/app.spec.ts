import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { App } from './app';

// test du composant principal, HttpTestingController remplace le vrai back (CM4)
describe('App', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify(); // verifie qu'il reste pas de requete en attente
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(App);
    expect(fixture.componentInstance).toBeTruthy();
  });

  it('should display the users from the API', async () => {
    // Arrange
    const fixture = TestBed.createComponent(App);

    // Act : detectChanges lance ngOnInit donc le GET
    fixture.detectChanges();
    const req = httpMock.expectOne('/api/utilisateurs');
    expect(req.request.method).toBe('GET');
    req.flush([{ id: 1, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' }]);
    await fixture.whenStable();

    // Assert
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('li')?.textContent).toContain('Jean Dupont');
  });
});
