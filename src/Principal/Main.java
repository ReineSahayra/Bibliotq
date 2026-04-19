package Principal;
import Entites.Livre;
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to your...........");
        Livre l1 = new Livre("L01", "Programmation Orientée Objet en Java", "Claude Delannoy");
        Livre l2 = new Livre("L02", "Architecture des Ordinateurs", "Andrew Tanenbaum");
        Livre l3 = new Livre("L03", "Réseaux Informatiques et IP", "James Kurose");
        Livre l4 = new Livre("L04", "Maîtriser PHP et MySQL", "Luke Welling");
        Livre l5 = new Livre("L05", "Bases de données avancées", "Georges Gardarin");
        Livre l6 = new Livre("L06", "L'art du Scripting", "Mark Lutz");
        Livre l7 = new Livre("L07", "La beaute", "Mark Lutz");
        Livre l8 = new Livre("L08", "Mon royaume", "Mark Lutz");
        Livre l9 = new Livre("L09", "MM", "Mark Lutz");
        Livre l10 = new Livre("L10", "Vieux père", "Mark Lutz");
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        System.out.println(l4);
        System.out.println(l5);
        System.out.println(l6);
        System.out.println(l7);
        System.out.println(l8);
        System.out.println(l9);
        System.out.println(l10);
}
}