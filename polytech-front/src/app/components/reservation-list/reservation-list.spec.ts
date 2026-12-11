import { ComponentFixture, TestBed } from '@angular/core/testing';
import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ReservationList } from './reservation-list';

describe('ReservationList', () => {
  let component: ReservationList;
  let fixture: ComponentFixture<ReservationList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ReservationList]
    }).compileComponents();

    fixture = TestBed.createComponent(ReservationList);
    component = fixture.componentInstance;

    // les inputs sont obligatoires, on les donne avec setInput (CM4)
    fixture.componentRef.setInput('reservations', [
      { id: 1, utilisateurId: 3, boiteId: 7, reservation: 2, dateDebut: '2026-12-03T10:00:00', dateFin: '2026-12-05T18:00:00' }
    ]);
    fixture.componentRef.setInput('boites', [
      { id: 7, nom: 'Boite du jardin', quantite: 10, description: null, latitude: null, longitude: null }
    ]);
    fixture.componentRef.setInput('utilisateur', { id: 3, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' });
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should display the name of the boite and the mail of the user', () => {
    const texte = (fixture.nativeElement as HTMLElement).textContent;
    expect(texte).toContain('Boite du jardin');
    expect(texte).toContain('jean@test.fr');
  });

  it('should emit modifier when the button is clicked', () => {
    // Arrange
    const spy = vi.fn();
    component.modifier.subscribe(spy);
    // Act
    const bouton = (fixture.nativeElement as HTMLElement).querySelector('td button') as HTMLButtonElement;
    bouton.click();
    // Assert
    expect(spy).toHaveBeenCalled();
  });
});
