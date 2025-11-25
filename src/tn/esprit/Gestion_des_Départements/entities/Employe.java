package tn.esprit.Gestion_des_Départements.entities;

import java.util.Objects;

public class Employe implements Comparable<Employe> {

    private int id;
    private String nom;
    private double salaire;

    public Employe() {}

    public Employe(int id, String nom, double salaire) {
        this.id = id;
        this.nom = nom;
        this.salaire = salaire;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getSalaire() {
        return salaire;
    }

    @Override
    public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "', salaire=" + salaire + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employe)) return false;
        Employe employe = (Employe) o;
        return id == employe.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Employe e) {
        return Integer.compare(this.id, e.id);
    }
}
