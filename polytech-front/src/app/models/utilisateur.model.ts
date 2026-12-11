// Modele d'un utilisateur, memes champs que UtilisateurDTO cote back
// pas de password ici, le back le renvoie jamais
export interface Utilisateur {
  id: number;
  nom: string;
  prenom: string;
  mail: string;
  username: string;
}

// Pour le POST (CreateUtilisateurDTO) : pas d'id vu que c'est la base qui le donne, mais il faut le password
// Omit enleve l'id et le & rajoute le password (types vus dans le CM1)
export type UtilisateurCreation = Omit<Utilisateur, 'id'> & { password: string };
