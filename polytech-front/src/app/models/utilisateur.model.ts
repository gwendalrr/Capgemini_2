export interface Utilisateur {
  id?: number;
  nom: string;
  prenom: string;
  mail: string;
  username: string;
}

export interface UtilisateurCreation {
  nom: string;
  prenom: string;
  mail: string;
  username: string;
  password: string;
}