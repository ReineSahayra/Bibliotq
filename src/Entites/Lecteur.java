package Entites;
public class Lecteur {
    private int age;
    private String prenom;
    private String nom;
    private String adresse;

    public Lecteur(int age, String prenom, String nom, String adresse) {
        this.age = age;
        this.prenom = prenom;
        this.nom = nom;
        this.adresse = adresse;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    @Override
    public String toString() {
        return "Lecteur N°" + id + " : " + getNomComplet();
    }
}

}
