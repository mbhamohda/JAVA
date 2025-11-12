package tn.esprit.gestionemployes.main;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ali", "Ben Salah", "Informatique", 2);
        Employe e2 = new Employe(1, "Mouna", "Trabelsi", "Finance", 3);
        Employe e3 = new Employe(2, "Sami", "Hammami", "Informatique", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("---- Liste initiale ----");
        societe.displayEmploye();

        System.out.println("\n---- Tri par ID ----");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n---- Tri par Département, Grade, Nom ----");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n---- Recherche avancée : Département Informatique ----");
        List<Employe> res = societe.rechercherParDepartement("Informatique");
        for (Employe e : res) {
            System.out.println(e);
        }
    }
}