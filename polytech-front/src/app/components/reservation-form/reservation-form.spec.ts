import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { ReservationForm } from './reservation-form';

describe('ReservationForm', () => {
  let component: ReservationForm;
  let fixture: ComponentFixture<ReservationForm>;
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ReservationForm],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    fixture = TestBed.createComponent(ReservationForm);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
    fixture.componentRef.setInput('utilisateurId', 3);
    fixture.componentRef.setInput('boites', []);
    await fixture.whenStable();
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should refuse an end date before the start date', () => {
    // Act
    component.reservationForm.setValue({ boiteId: 7, reservation: 1, dateDebut: '2026-12-05T10:00', dateFin: '2026-12-03T10:00' });
    // Assert
    expect(component.reservationForm.hasError('datesInvalides')).toBe(true);
  });

  it('should POST the reservation and emit enregistre', () => {
    // Arrange
    const spy = vi.fn();
    component.enregistre.subscribe(spy);
    component.reservationForm.setValue({ boiteId: 7, reservation: 2, dateDebut: '2026-12-03T10:00', dateFin: '2026-12-05T10:00' });

    // Act
    component.onSubmit();

    // Assert
    const req = httpMock.expectOne('/api/reservations');
    expect(req.request.method).toBe('POST');
    expect(req.request.body.utilisateurId).toBe(3);
    req.flush({ id: 1, ...req.request.body });
    expect(spy).toHaveBeenCalled();
  });
});
