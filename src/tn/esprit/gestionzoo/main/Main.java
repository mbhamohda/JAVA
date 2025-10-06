package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {
        int x;
        boolean test;
Zoo zoo1=new Zoo("belvidere","Tunis",2);

Aquatic aquatic=new Aquatic("Poisson", "Requin", 8, false, "océan");
Aquatic fish = new Aquatic("FishFamily", "Fish", 2, false, "sea");
Terrestrial terrestrial=new Terrestrial("Mammifère", "Tigre", 6, true, 4);
Dauphin dauphin=new Dauphin("Cétacé", "Flipper", 10, true, "mer", 25.5f);
Pingouin pingouin=new Pingouin("Oiseau", "Pingouin royal", 5, false, "bassin", 12.3f);

Animal lion=new Animal("fefef","Lion",3,true);
Animal DRAGON=new Animal("ededf","DRAGON",7,false);
Animal elephant = new Animal("Elephant", "Elephant", 10, true);


        System.out.println("Add Lion: " + zoo1.addAnimal(lion));
        System.out.println("A" +
                "dd DRAGON: " + zoo1.addAnimal(DRAGON));
        System.out.println("Add Elephant: " + zoo1.addAnimal(elephant));

      zoo1.afficher();
      x=zoo1.searchAnimal(elephant);
      if (x==-1){System.out.println("animeau non trouvé");}
      else
          System.out.println("animeau trouvé");

        test =zoo1.removeAnimal(DRAGON);
        if (test==true) System.out.println("removed");
        else System.out.println("can't find it");

        test=zoo1.isZooFull();
        if (test==true) System.out.println("zoo is full");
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