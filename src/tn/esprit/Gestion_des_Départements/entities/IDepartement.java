package tn.esprit.Gestion_des_Départements.entities;

public interface IDepartement<T> {
    void ajouterDepartement(T t);

    boolean rechercherDepartement(String nomDepartement);

    boolean rechercherDepartement(T t);

    void supprimerDepartement(T t);

    void afficherDepartements();

    void trierDepartementsParId();

    void trierDepartementsParNomEtNombreEmployes();


}
