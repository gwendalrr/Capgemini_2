import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

// Guard (CM2) : on le met sur les routes qui demandent d'etre connecte
// si on est pas connecte on est renvoye sur la page de connexion,
// avec returnUrl pour revenir sur la page demandee apres
export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isAuthenticated()) {
    return true;
  }

  return router.createUrlTree(['/connexion'], {
    queryParams: { returnUrl: state.url }
  });
};
