import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { beforeEach, describe, expect, it } from 'vitest';
import { BoiteForm } from './boite-form';

describe('BoiteForm', () => {
  let component: BoiteForm;
  let fixture: ComponentFixture<BoiteForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [BoiteForm],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])]
    }).compileComponents();

    fixture = TestBed.createComponent(BoiteForm);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should disable the submit button when the form is invalid', async () => {
    // Arrange : formulaire vide (pas de nom)
    // Act
    await fixture.whenStable();
    // Assert
    const bouton = (fixture.nativeElement as HTMLElement).querySelector('button[type=submit]') as HTMLButtonElement;
    expect(component.boiteForm.invalid).toBe(true);
    expect(bouton.disabled).toBe(true);
  });

  it('should enable the submit button when the form is valid', async () => {
    // Arrange & Act
    component.boiteForm.setValue({ nom: 'Test', description: '', quantite: 3, latitude: 47.39, longitude: 0.68 });
    await fixture.whenStable();
    // Assert
    const bouton = (fixture.nativeElement as HTMLElement).querySelector('button[type=submit]') as HTMLButtonElement;
    expect(bouton.disabled).toBe(false);
  });
});
