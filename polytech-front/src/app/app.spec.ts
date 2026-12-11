import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { beforeEach, describe, expect, it } from 'vitest';
import { App } from './app';

// test du composant principal (barre de navigation)
describe('App', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideRouter([])]
    }).compileComponents();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(App);
    expect(fixture.componentInstance).toBeTruthy();
  });

  it('should display the title and the links', async () => {
    // Arrange & Act
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();

    // Assert
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('.titre')?.textContent).toContain('Open Data Polytech 2026');
    expect(compiled.querySelectorAll('mat-toolbar a').length).toBe(3);
  });
});
