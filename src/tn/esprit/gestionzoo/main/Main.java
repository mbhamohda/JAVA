package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;
public class Main {
    public static void main(String[] args) {
        int x;
        boolean test;
Zoo zoo1=new Zoo("belvidere","Tunis",2);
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


    }
}