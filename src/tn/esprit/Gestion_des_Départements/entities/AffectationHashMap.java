package tn.esprit.Gestion_des_Départements.entities;

import java.util.*;

public class AffectationHashMap {

    private Map<Employe, Departement> map = new HashMap<>();

    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (map.containsKey(e)) {
            System.out.println("⚠ Cet employé est déjà affecté à un département.");
        } else {
            map.put(e, d);
            System.out.println("✔ Affectation ajoutée.");
        }
    }

    public void afficherEmployesEtDepartements() {
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
    }

    public void supprimerEmploye(Employe e) {
        map.remove(e);
    }

    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }

    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }

    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map);
    }
}
