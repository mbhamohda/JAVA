package tn.esprit.Gestion_des_Départements.main;

import tn.esprit.Gestion_des_Départements.entities.*;

public class Main {
    public static void main(String[] args) {

        AffectationHashMap gestion = new AffectationHashMap();

        Employe e1 = new Employe(1, "Ali", 1200);
        Employe e2 = new Employe(2, "Sami", 1500);
        Employe e3 = new Employe(3, "Mouna", 1300);

        Departement d1 = new Departement(1, "Informatique", 20);
        Departement d2 = new Departement(2, "RH", 10);

        gestion.ajouterEmployeDepartement(e1, d1);
        gestion.ajouterEmployeDepartement(e2, d1);
        gestion.ajouterEmployeDepartement(e3, d2);

        gestion.afficherEmployesEtDepartements();
    }
}
