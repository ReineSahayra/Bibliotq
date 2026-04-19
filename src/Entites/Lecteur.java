package Entites;
public class Lecteur {
    private int age;
    private String nom;
    private String prenom;
    private String adresse;
    public Lecteur(int age, String prenom, String nom, String adresse) {
        this.age = age;
        this.prenom = prenom;
        this.nom = nom;
        this.adresse = adresse;
    }
    public Lecteur() {
    }
    public int getAge() {
        return age; }
    public void setAge() {
        this.age = age; }
    public String getNom() {
        return nom; }
    public void setNom() {
        this.nom = nom; }
    public String getPrenom() {
        return prenom; }
    public void setPrenom() {
        this.prenom = prenom; }
    public String getAdresse() {
        return adresse; }
    public void setAdresse() {
        this.adresse = adresse; }
    @Override
    public String toString() {
        return "Lecteur " + age + " : " + prenom + " " + nom+""+ adresse +"";
    }
}