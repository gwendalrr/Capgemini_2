import { AfterViewInit, Component, ViewChild, effect, input, output } from '@angular/core';
import { DatePipe } from '@angular/common';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { Reservation } from '../../models/reservation.model';
import { Boite } from '../../models/boite.model';
import { Utilisateur } from '../../models/utilisateur.model';

// Composant enfant : tableau pagine des reservations d'un utilisateur
// il fait aucun appel HTTP, il recoit tout du parent et lui renvoie les clics
@Component({
  selector: 'app-reservation-list',
  imports: [DatePipe, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule],
  templateUrl: './reservation-list.html',
  styleUrl: './reservation-list.css'
})
export class ReservationList implements AfterViewInit {
  // input() / output() = version Angular 21 des @Input / @Output vus en TD (CM2)
  reservations = input.required<Reservation[]>();
  boites = input.required<Boite[]>();
  utilisateur = input.required<Utilisateur>();
  modifier = output<Reservation>();
  supprimer = output<Reservation>();

  displayedColumns = ['lieu', 'utilisateur', 'reservation', 'dateDebut', 'dateFin', 'actions'];
  dataSource = new MatTableDataSource<Reservation>([]);

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  constructor() {
    // a chaque fois que le parent change la liste on met a jour le tableau
    effect(() => {
      this.dataSource.data = this.reservations();
    });
  }

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  // le back renvoie juste boiteId, donc on cherche le nom du lieu dans la liste des boites
  nomBoite(boiteId: number): string {
    return this.boites().find((b) => b.id === boiteId)?.nom ?? 'Boite ' + boiteId;
  }
}
