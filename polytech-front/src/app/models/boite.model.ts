// Modele d'une boite de nuit (BoiteDTO du back)
export interface Boite {
  id: number;
  nom: string;
  quantite: number;
  description: string | null; // la description peut etre vide en base
}
