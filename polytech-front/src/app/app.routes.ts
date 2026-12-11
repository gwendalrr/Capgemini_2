import { Routes } from '@angular/router';
import { BoiteList } from './components/boite-list/boite-list';
import { BoiteForm } from './components/boite-form/boite-form';
import { UtilisateurList } from './components/utilisateur-list/utilisateur-list';
import { UtilisateurForm } from './components/utilisateur-form/utilisateur-form';
import { ReservationPage } from './components/reservation-page/reservation-page';

// les routes de l'appli (CM2 Angular Router)
// :id = parametre dans l'url, on le recupere avec ActivatedRoute dans le composant
export const routes: Routes = [
  { path: '', redirectTo: 'boites', pathMatch: 'full' },
  { path: 'boites', component: BoiteList },
  { path: 'boites/nouvelle', component: BoiteForm },
  { path: 'boites/:id', component: BoiteForm },
  { path: 'utilisateurs', component: UtilisateurList },
  { path: 'utilisateurs/nouveau', component: UtilisateurForm },
  { path: 'utilisateurs/:id', component: UtilisateurForm },
  { path: 'reservations', component: ReservationPage },
  // url inconnue -> on revient sur la liste
  { path: '**', redirectTo: 'boites' }
];
