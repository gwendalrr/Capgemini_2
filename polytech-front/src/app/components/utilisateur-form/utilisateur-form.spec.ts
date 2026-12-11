import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { beforeEach, describe, expect, it } from 'vitest';
import { UtilisateurForm } from './utilisateur-form';

describe('UtilisateurForm', () => {
  let component: UtilisateurForm;
  let fixture: ComponentFixture<UtilisateurForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UtilisateurForm],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])]
    }).compileComponents();

    fixture = TestBed.createComponent(UtilisateurForm);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should refuse a bad mail', () => {
    // Arrange & Act
    component.utilisateurForm.controls.mail.setValue('pasunmail');
    // Assert
    expect(component.utilisateurForm.controls.mail.hasError('email')).toBe(true);
  });

  it('should ask the password when creating', () => {
    const champ = (fixture.nativeElement as HTMLElement).querySelector('input[type=password]');
    expect(champ).not.toBeNull();
  });
});
