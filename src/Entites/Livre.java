package Entites;

public class Livre {
    private String isbn;
    private String titre;
    private String auteur;
    private boolean estEmprunte;

    public Livre(String isbn, String titre, String auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.estEmprunte = false;
    }

    public Livre() {
    }

    public String getIsbn() {
        return isbn; }
    public void setIsbn() {
        this.isbn = isbn; }

    public String getTitre() {
        return titre; }
    public void setTitre() {
        this.titre = titre; }

    public String getAuteur() {
        return auteur; }
    public void setAuteur() {
        this.auteur = auteur; }

    public boolean isEstEmprunte() {
        return estEmprunte; }
    public void setEstEmprunte() {
        this.estEmprunte = estEmprunte; }

    @Override
    public String toString() {
        return "Livre [" + isbn + "] : " + titre + " - " + auteur;
    }
}