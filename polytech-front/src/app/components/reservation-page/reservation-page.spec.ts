import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { ReservationPage } from './reservation-page';

describe('ReservationPage', () => {
  let component: ReservationPage;
  let fixture: ComponentFixture<ReservationPage>;
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ReservationPage],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    fixture = TestBed.createComponent(ReservationPage);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should load the reservations of the chosen user', () => {
    // Arrange : chargement des utilisateurs et des boites au demarrage
    fixture.detectChanges();
    httpMock.expectOne('/api/utilisateurs').flush([]);
    httpMock.expectOne('/api/boites').flush([]);

    // Act
    component.choisirUtilisateur({ id: 3, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' });

    // Assert : GET des reservations de l'utilisateur 3
    const req = httpMock.expectOne('/api/utilisateurs/3/reservations');
    expect(req.request.method).toBe('GET');
    req.flush([]);
  });
});
