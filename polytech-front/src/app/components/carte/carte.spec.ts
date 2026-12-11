import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { Carte } from './carte';

describe('Carte', () => {
  let component: Carte;
  let fixture: ComponentFixture<Carte>;
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Carte],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    fixture = TestBed.createComponent(Carte);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
    fixture.destroy();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should add a marker for each boite with coordinates', async () => {
    // Act : detectChanges -> ngAfterViewInit -> creation de la carte + GET des boites
    fixture.detectChanges();
    httpMock.expectOne('/api/boites').flush([
      { id: 1, nom: 'A', quantite: 1, description: null, latitude: '47.39', longitude: '0.69' },
      { id: 2, nom: 'B', quantite: 2, description: null, latitude: '47.40', longitude: '0.70' },
      { id: 3, nom: 'Sans coordonnees', quantite: 3, description: null, latitude: null, longitude: null }
    ]);
    await fixture.whenStable();

    // Assert : 2 marqueurs, la boite sans coordonnees est ignoree
    const marqueurs = (fixture.nativeElement as HTMLElement).querySelectorAll('.leaflet-marker-icon');
    expect(marqueurs.length).toBe(2);
  });
});
