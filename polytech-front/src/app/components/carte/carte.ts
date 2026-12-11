import { AfterViewInit, Component, OnDestroy, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { MatSnackBar } from '@angular/material/snack-bar';
import * as L from 'leaflet';
import { BoiteService } from '../../services/boite.service';
import { Boite } from '../../models/boite.model';
import { Erreur } from '../../models/erreur.model';

// icone des marqueurs : avec Angular, Leaflet trouve pas ses images par defaut
// donc on les copie dans /leaflet (voir "assets" dans angular.json) et on donne le chemin (comme dans le tuto DigitalOcean)
const iconeBoite = L.icon({
  iconUrl: 'leaflet/marker-icon.png',
  iconRetinaUrl: 'leaflet/marker-icon-2x.png',
  shadowUrl: 'leaflet/marker-shadow.png',
  iconSize: [25, 41],
  iconAnchor: [12, 41],
  popupAnchor: [1, -34],
  tooltipAnchor: [16, -28],
  shadowSize: [41, 41]
});

// Page "Carte" : les boites a livres sur une carte Leaflet (TP3)
@Component({
  selector: 'app-carte',
  templateUrl: './carte.html',
  styleUrl: './carte.css'
})
export class Carte implements AfterViewInit, OnDestroy {
  private boiteService = inject(BoiteService);
  private snackBar = inject(MatSnackBar);
  private map?: L.Map;

  // la div #map doit exister avant de creer la carte, d'ou le ngAfterViewInit
  ngAfterViewInit(): void {
    this.initMap();
    this.ajouterMarqueurs();
  }

  // sinon erreur "Map container is already initialized" quand on revient sur la page
  ngOnDestroy(): void {
    this.map?.remove();
  }

  private initMap(): void {
    // centree sur Tours
    this.map = L.map('map', {
      center: [47.39, 0.69],
      zoom: 12
    });

    // le fond de carte vient d'OpenStreetMap
    L.tileLayer('https://tile.openstreetmap.org/{z}/{x}/{y}.png', {
      maxZoom: 19,
      minZoom: 3,
      attribution: '&copy; <a href="http://www.openstreetmap.org/copyright">OpenStreetMap</a>'
    }).addTo(this.map);
  }

  // un marqueur par boite qui a des coordonnees
  private ajouterMarqueurs(): void {
    this.boiteService.getBoites().subscribe({
      next: (boites) => {
        for (const boite of boites) {
          if (!boite.latitude || !boite.longitude || !this.map) {
            continue;
          }
          L.marker([Number(boite.latitude), Number(boite.longitude)], { icon: iconeBoite })
            .bindPopup(this.creerPopup(boite))
            .addTo(this.map);
        }
      },
      error: (err: HttpErrorResponse) => {
        const erreur = err.error as Erreur | null;
        this.snackBar.open(erreur?.message ?? 'Erreur avec le back', 'OK', { duration: 5000 });
      }
    });
  }

  // bulle affichee au clic sur un marqueur
  // on passe par textContent et pas du HTML en string, comme ca un nom bizarre en base peut pas injecter du HTML
  private creerPopup(boite: Boite): HTMLElement {
    const div = document.createElement('div');
    const nom = document.createElement('strong');
    nom.textContent = boite.nom;
    const quantite = document.createElement('div');
    quantite.textContent = 'Quantité : ' + boite.quantite;
    div.append(nom, quantite);
    if (boite.description) {
      const description = document.createElement('div');
      description.textContent = boite.description;
      div.append(description);
    }
    return div;
  }
}
