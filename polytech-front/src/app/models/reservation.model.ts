// Modele d'une reservation (ReservationDTO)
// comme dans le back on a juste les id de l'utilisateur et de la boite, pas les objets entiers
export interface Reservation {
  id: number;
  utilisateurId: number;
  boiteId: number;
  reservation: number; // nombre de places
  dateDebut: string; // le LocalDateTime java arrive en string, ex "2026-12-03T10:00:00"
  dateFin: string;
}
