export interface Reservation {
  id?: number;
  utilisateurId: number;
  boiteId: number;
  reservation: number;
  dateDebut: string;
  dateFin: string;
}