package tn.esprit.gestionzoo.entities;
public class Zoo {

Animal [] animals;
String name;
String city;
final int nbrCages;
int animeaucount;
static final int MAX_ANIMAUX = 25;
public Zoo(String name,String city,int nbrCages){
    if (nbrCages > MAX_ANIMAUX) {
        System.out.println("Le nombre de cages dépasse la capacité maximale");
        this.nbrCages = MAX_ANIMAUX;
    }
    else {
        this.nbrCages = nbrCages;
    }

    this.name=name;
    this.city=city;

    this.animals=new Animal[nbrCages];

}




    public void addAnimal(Animal animal) throws ZooFullException,InvalidAgeException{
    if (isZooFull()) {
        throw new ZooFullException("zoo is full" + animal.name);
    }
    if(animal.getAge() < 0){
        throw new InvalidAgeException("age d'animal individe : l'age ne peut pas etre negatif. ");
    }
        animals[animeaucount]=animal;
        animeaucount++;
      System.out.println("animal ajouter avec succes");

    }

    public void afficher(){
    for (int i=0;i<animeaucount;i++)
    System.out.println(animals[i]);
    }

    public int searchAnimal(Animal animal){
    for (int i=0;i<animeaucount;i++) {
        if (animal.getName() == animals[i].getName()) {
            return i;
        }
    }
    return -1;
    }

    public boolean removeAnimal(Animal animal){
        int x=searchAnimal(animal);
     if (searchAnimal(animal) == -1 ) return false;
     else{
         for (int i=x;i<animeaucount-1;i++) {
             animals[i] = animals[i + 1];
         }
         animals[animeaucount - 1] = null;
         animeaucount--;
         return true;
     }
    }

    public boolean isZooFull() {
        return animeaucount >= nbrCages;
    }

    Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.animeaucount > z2.animeaucount) {
            return z1;
        } else {
            return z2;
        }
    }
}
