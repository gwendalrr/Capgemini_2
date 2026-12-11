import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { Connexion } from './connexion';

describe('Connexion', () => {
  let component: Connexion;
  let fixture: ComponentFixture<Connexion>;
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    localStorage.clear();
    await TestBed.configureTestingModule({
      imports: [Connexion],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])]
    }).compileComponents();

    fixture = TestBed.createComponent(Connexion);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
    await fixture.whenStable();
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should disable the login button when the form is empty', () => {
    const bouton = (fixture.nativeElement as HTMLElement).querySelector('button[type=submit]') as HTMLButtonElement;
    expect(bouton.disabled).toBe(true);
  });

  it('should display the message of the back on a 401', async () => {
    // Arrange
    component.loginForm.setValue({ username: 'jdupont', password: 'faux' });

    // Act
    component.onSubmit();
    httpMock
      .expectOne('/api/auth/login')
      .flush({ status: 401, message: 'Username ou mot de passe incorrect' }, { status: 401, statusText: 'Unauthorized' });
    await fixture.whenStable();

    // Assert
    expect((fixture.nativeElement as HTMLElement).querySelector('.erreur')?.textContent).toContain('incorrect');
  });
});
