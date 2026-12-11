import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { BoiteList } from './boite-list';
import { Boite } from '../../models/boite.model';

describe('BoiteList', () => {
  let component: BoiteList;
  let fixture: ComponentFixture<BoiteList>;
  let httpMock: HttpTestingController;

  // 7 fausses boites pour tester la pagination (5 par page)
  const fausseBoites: Boite[] = Array.from({ length: 7 }, (_, i) => ({
    id: i + 1,
    nom: 'Boite ' + (i + 1),
    quantite: i,
    description: null,
    latitude: '47.39',
    longitude: '0.68'
  }));

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [BoiteList],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])]
    }).compileComponents();

    fixture = TestBed.createComponent(BoiteList);
    component = fixture.componentInstance;
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should display only 5 boites on the first page', async () => {
    // Act : detectChanges lance ngOnInit donc le GET
    fixture.detectChanges();
    httpMock.expectOne('/api/boites').flush(fausseBoites);
    await fixture.whenStable();

    // Assert
    const lignes = (fixture.nativeElement as HTMLElement).querySelectorAll('tr.mat-mdc-row');
    expect(component.dataSource.data.length).toBe(7);
    expect(lignes.length).toBe(5);
    expect(lignes[0].textContent).toContain('Boite 1');
  });
});
