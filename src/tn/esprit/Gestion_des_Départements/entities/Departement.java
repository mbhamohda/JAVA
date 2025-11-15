package tn.esprit.Gestion_des_Départements.entities;
import java.util.Objects;

public class Departement {

    private  int id;
    private  String nomDepartement;
    private  int nombreEmployee;

    public Departement() {}


    public Departement(int id, String nomDepartement, int nombreEmployee) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreEmployee = nombreEmployee;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNomDepartement() {
        return nomDepartement;
    }
    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }
    public int getNombreEmployee() {
        return nombreEmployee;
    }
    public void setNombreEmployee(int nombreEmployee) {
        this.nombreEmployee = nombreEmployee;
    }

    @Override
    public boolean  equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Departement x= (Departement) o;
        return id == x.id && Objects.equals(nomDepartement,x.nomDepartement);

    }

    @Override
    public int  hashCode() {
        return Objects.hash(id, nomDepartement);
    }



    @Override
    public String toString() {

        return "Departement{" + "id=" + id + ", nom='" + nomDepartement + '\'' + ", nombreEmployes=" + nombreEmployee + '}';
    }
}
