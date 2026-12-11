import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { UtilisateurList } from './utilisateur-list';

describe('UtilisateurList', () => {
  let component: UtilisateurList;
  let fixture: ComponentFixture<UtilisateurList>;
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UtilisateurList],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])]
    }).compileComponents();

    fixture = TestBed.createComponent(UtilisateurList);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should display the users from the API', async () => {
    fixture.detectChanges();
    httpMock
      .expectOne('/api/utilisateurs')
      .flush([{ id: 1, nom: 'Dupont', prenom: 'Jean', mail: 'jean@test.fr', username: 'jdupont' }]);
    await fixture.whenStable();

    const texte = (fixture.nativeElement as HTMLElement).textContent;
    expect(texte).toContain('jean@test.fr');
  });
});
