package Entites;
import java.util.Date;
public class Emprunt {
        private Date dateEmprunt;
        private Livre livre;
        private Lecteur lecteur;
        private int delai;
        private int nblivreP;

        public Emprunt(Date dateEmprunt, Livre livre, Lecteur lector, int delai, int nblivreP) {
            this.dateEmprunt = dateEmprunt;
            this.livre = livre;
            this.lecteur = lector;
            this.delai = delai;
            this.nblivreP = nblivreP;
        }
            @Override
            public String toString() {
                return "Emprunt du " + dateEmprunt + " | Livre : " + livre.getTitre() + " | Lecteur : " + lecteur.getNom();
            }
}
