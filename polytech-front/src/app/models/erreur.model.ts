// JSON renvoye par le back quand ca plante (ErreurDTO du GlobalExceptionHandler)
// ex : { "status": 404, "erreur": "Not Found", "message": "Boite introuvable : 99", "date": "..." }
export interface Erreur {
  status: number;
  erreur: string;
  message: string;
  date: string;
}
