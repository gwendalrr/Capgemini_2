import { AfterViewInit, Component, OnInit, ViewChild, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { RouterLink } from '@angular/router';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar } from '@angular/material/snack-bar';
import { BoiteService } from '../../services/boite.service';
import { Boite } from '../../models/boite.model';
import { Erreur } from '../../models/erreur.model';
import { AuthService } from '../../services/auth.service';

// Page "Données" : tableau pagine de toutes les boites a livres avec leur quantite
// on alimente le tableau avec une MatTableDataSource comme demande dans le sujet
@Component({
  selector: 'app-boite-list',
  imports: [RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule],
  templateUrl: './boite-list.html',
  styleUrl: './boite-list.css'
})
export class BoiteList implements OnInit, AfterViewInit {
  private boiteService = inject(BoiteService);
  private snackBar = inject(MatSnackBar);
  // pour cacher la suppression quand on est pas connecte (TP3)
  protected authService = inject(AuthService);

  // colonnes affichees dans l'ordre (memes noms que les matColumnDef du html)
  displayedColumns = ['nom', 'description', 'quantite', 'pointGeo', 'actions'];
  dataSource = new MatTableDataSource<Boite>([]);

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  ngOnInit(): void {
    this.chargerBoites();
  }

  // le paginator existe seulement une fois la vue creee, d'ou le ngAfterViewInit (doc Material)
  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  chargerBoites(): void {
    this.boiteService.getBoites().subscribe({
      next: (boites) => (this.dataSource.data = boites),
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  supprimer(boite: Boite): void {
    if (!confirm(`Supprimer "${boite.nom}" ?`)) {
      return;
    }
    this.boiteService.deleteBoite(boite.id).subscribe({
      next: () => {
        this.snackBar.open('Boite supprimée', 'OK', { duration: 3000 });
        this.chargerBoites();
      },
      // ex : 409 si la boite a encore des reservations
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  // affiche le message de l'ErreurDTO du back en bas de l'ecran
  private afficherErreur(err: HttpErrorResponse): void {
    const erreur = err.error as Erreur | null;
    this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
  }
}
