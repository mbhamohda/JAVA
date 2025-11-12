package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {

        // Réduire le nombre de cages à 3 comme demandé
        Zoo zoo1 = new Zoo("belvidere", "Tunis", 3);

        // Création des animaux
        Aquatic aquatic = new Aquatic("Poisson", "Requin", 8, false, "océan");
        Aquatic fish = new Aquatic("FishFamily", "Fish", 2, false, "sea");
        Terrestrial terrestrial = new Terrestrial("Mammifère", "Tigre", 6, true, 4);
        Dauphin dauphin = new Dauphin("Cétacé", "Flipper", 10, true, "mer", 25.5f);
        Pingouin pingouin = new Pingouin("Oiseau", "Pingouin royal", 5, false, "bassin", 12.3f);

        Animal lion = new Animal("fefef", "Lion", 3, true);
        Animal dragon = new Animal("ededf", "DRAGON", -7, false);
        Animal elephant = new Animal("Elephant", "Elephant", 10, true);

        // Ajout des animaux dans un bloc try/catch afin d'éviter l'arrêt du programme
        System.out.println("\n=== Tentative d'ajout des animaux ===");

        try {
            zoo1.addAnimal(lion);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }


        try {
            zoo1.addAnimal(dragon);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }


        try {
            zoo1.addAnimal(elephant);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }


        // 4e animal => doit déclencher l'exception
        try {
            zoo1.addAnimal(aquatic);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }



        // Le reste du programme continue normalement
        System.out.println("\n=== Autres actions du programme ===");

        zoo1.afficher();

        int x = zoo1.searchAnimal(elephant);
        if (x == -1) {
            System.out.println("animal non trouvé");
        } else {
            System.out.println("animal trouvé");
        }

        boolean test = zoo1.removeAnimal(dragon);
        if (test) System.out.println("removed");
        else System.out.println("can't find it");

        if (zoo1.isZooFull()) System.out.println("zoo is full");
        else System.out.println("not full");

        fish.swim();
        dauphin.swim();
        pingouin.swim();

        System.out.println(aquatic);
        System.out.println(terrestrial);
        System.out.println(dauphin);
        System.out.println(pingouin);
    }
}
