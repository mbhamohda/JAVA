package tn.esprit.gestionzoo.entities;
public class Animal {

    String family;
    String name;
    int age;
    boolean isMammal;

    public Animal (String family,String name,int age,boolean isMammal){
        this.family=family;
        this.name=name;
        setAge(age);
        this.isMammal=isMammal;
    }

    public Animal() {
    }

    public String getFamily() {
        return family;
    }

    public String getName(){
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isMammal() {
        return isMammal;
    }

    //setters

    public void setFamily(String family) {
        this.family = family;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("age negative");
            this.age = 0;
        } else {
            this.age = age;
        }
    }
    public void setMammal(boolean isMammal) {
        this.isMammal = isMammal;
    }
    @Override
    public String toString() {
        return "Animal{name='" + name + "', family='" + family + "', age=" + age + ", isMammal=" + isMammal + "}";
    }

}
