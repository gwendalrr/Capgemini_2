import { Routes } from '@angular/router';
import { BoiteList } from './components/boite-list/boite-list';
import { BoiteForm } from './components/boite-form/boite-form';
import { UtilisateurList } from './components/utilisateur-list/utilisateur-list';
import { UtilisateurForm } from './components/utilisateur-form/utilisateur-form';
import { ReservationPage } from './components/reservation-page/reservation-page';
import { Connexion } from './components/connexion/connexion';
import { Carte } from './components/carte/carte';
import { authGuard } from './guards/auth.guard';

// les routes de l'appli (CM2 Angular Router)
// :id = parametre dans l'url, on le recupere avec ActivatedRoute dans le composant
// canActivate: [authGuard] = il faut etre connecte (TP3), sinon on part sur /connexion
export const routes: Routes = [
  { path: '', redirectTo: 'boites', pathMatch: 'full' },

  // pages accessibles sans etre connecte
  { path: 'connexion', component: Connexion },
  { path: 'inscription', component: UtilisateurForm },
  { path: 'boites', component: BoiteList },
  { path: 'carte', component: Carte },

  // pages protegees
  { path: 'boites/nouvelle', component: BoiteForm, canActivate: [authGuard] },
  { path: 'boites/:id', component: BoiteForm, canActivate: [authGuard] },
  { path: 'utilisateurs', component: UtilisateurList, canActivate: [authGuard] },
  { path: 'utilisateurs/nouveau', component: UtilisateurForm, canActivate: [authGuard] },
  { path: 'utilisateurs/:id', component: UtilisateurForm, canActivate: [authGuard] },
  { path: 'reservations', component: ReservationPage, canActivate: [authGuard] },

  // url inconnue -> on revient sur la liste
  { path: '**', redirectTo: 'boites' }
];
