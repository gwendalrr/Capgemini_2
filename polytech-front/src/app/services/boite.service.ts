import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Boite } from '../models/boite.model';

@Injectable({
  providedIn: 'root',
})
export class BoiteService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = '/api/boites';

  getAll(): Observable<Boite[]> {
    return this.http.get<Boite[]>(this.apiUrl);
  }

  getById(id: number): Observable<Boite> {
    return this.http.get<Boite>(`${this.apiUrl}/${id}`);
  }

  create(boite: Boite): Observable<Boite> {
    return this.http.post<Boite>(this.apiUrl, boite);
  }

  update(id: number, boite: Boite): Observable<Boite> {
    return this.http.put<Boite>(`${this.apiUrl}/${id}`, boite);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}