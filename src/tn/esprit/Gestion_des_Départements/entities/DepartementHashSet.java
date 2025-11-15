package tn.esprit.Gestion_des_Départements.entities;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
public class DepartementHashSet implements IDepartement<Departement> {
    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        if(departements.add(d)){
            System.out.println("Département ajouté : " + d);
        }else{
            System.out.println("departement deja existe : " + d);
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
     public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);

    }
    @Override
    public void supprimerDepartement(Departement d) {
       if (departements.remove(d)){
           System.out.println("Département supprimé : " + d);
       }else{
           System.out.println("departement introuvable ");
       }
    }

    @Override
    public void afficherDepartements() {
        departements.forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> list = new ArrayList<>(departements);

        list.sort(Comparator.comparingInt(Departement::getId));

        System.out.println("Tri par ID : ");
        list.forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> list = new ArrayList<>(departements);

        list.sort(Comparator
                .comparing(Departement::getNomDepartement)
                .thenComparing(Departement::getNombreEmployee));

        System.out.println("Tri par Nom + NombreEmployes :");
        list.forEach(System.out::println);
    }
}
