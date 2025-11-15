package tn.esprit.Gestion_des_Départements.main;
import  tn.esprit.Gestion_des_Départements.entities.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 20);
        Departement d2 = new Departement(2, "RH", 10);
        Departement d3 = new Departement(3, "Marketing", 15);
        Departement d4 = new Departement(1, "Informatique", 20);  // doublon

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);
        gestion.ajouterDepartement(d4);

        gestion.afficherDepartements();

        System.out.println("Recherche par nom (RH) : " + gestion.rechercherDepartement("RH"));

        gestion.trierDepartementsParId();
        gestion.trierDepartementsParNomEtNombreEmployes();
    }
}
