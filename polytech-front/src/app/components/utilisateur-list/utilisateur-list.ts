import { AfterViewInit, Component, OnInit, ViewChild, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { RouterLink } from '@angular/router';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar } from '@angular/material/snack-bar';
import { UtilisateurService } from '../../services/utilisateur.service';
import { Utilisateur } from '../../models/utilisateur.model';
import { Erreur } from '../../models/erreur.model';

// Page "Utilisateurs" : meme principe que BoiteList (gestion et consultation des utilisateurs)
@Component({
  selector: 'app-utilisateur-list',
  imports: [RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule],
  templateUrl: './utilisateur-list.html',
  styleUrl: './utilisateur-list.css'
})
export class UtilisateurList implements OnInit, AfterViewInit {
  private utilisateurService = inject(UtilisateurService);
  private snackBar = inject(MatSnackBar);

  displayedColumns = ['nom', 'prenom', 'mail', 'username', 'actions'];
  dataSource = new MatTableDataSource<Utilisateur>([]);

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  ngOnInit(): void {
    this.chargerUtilisateurs();
  }

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  chargerUtilisateurs(): void {
    this.utilisateurService.getUtilisateurs().subscribe({
      next: (utilisateurs) => (this.dataSource.data = utilisateurs),
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  supprimer(utilisateur: Utilisateur): void {
    if (!confirm(`Supprimer ${utilisateur.prenom} ${utilisateur.nom} ?`)) {
      return;
    }
    this.utilisateurService.deleteUtilisateur(utilisateur.id).subscribe({
      next: () => {
        this.snackBar.open('Utilisateur supprimé', 'OK', { duration: 3000 });
        this.chargerUtilisateurs();
      },
      // 409 si il a encore des reservations
      error: (err: HttpErrorResponse) => this.afficherErreur(err)
    });
  }

  private afficherErreur(err: HttpErrorResponse): void {
    const erreur = err.error as Erreur | null;
    this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
  }
}
