// Modele d'une boite a livres (BoiteDTO du back)
export interface Boite {
  id: number;
  nom: string;
  quantite: number;
  description: string | null; // la description peut etre vide en base
  latitude: string | null; // coordonnees GPS (table coordonnees), en string comme dans la base
  longitude: string | null;
}
