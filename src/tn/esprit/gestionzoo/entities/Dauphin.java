package tn.esprit.gestionzoo.entities;

public class Dauphin extends Aquatic {
    protected float swimmingspeed;
    public Dauphin() {}
    public Dauphin(String family,String name,int age,boolean isMammal,String habitat,float swimmingspeed) {
        super(family,name,age,isMammal,habitat);
        this.swimmingspeed=swimmingspeed;
    }
    @Override
    public String toString() {
        return "Dolphin {" + "family='" + family + "', name='" + name + "', age=" + age + ", isMammal=" + isMammal + ", habitat='" + habitat + "', swimmingspeed=" + swimmingspeed + "}";
    }

    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }
}
