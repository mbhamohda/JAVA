package tn.esprit.gestionzoo.entities;

public class Pingouin extends Aquatic {
    protected float swimmingdepth;
    public Pingouin(){}
    public Pingouin(String family,String name,int age,boolean isMammal,String habitat,float swimmingdepth){
        super(family,name,age,isMammal,habitat);
        this.swimmingdepth=swimmingdepth;
    }

    @Override
    public String toString() {
        return "Pengouin {" +
                "family='" + family + "', name='" + name + "', age=" + age +
                ", isMammal=" + isMammal +
                ", habitat='" + habitat + "', swimmingDepth=" + swimmingdepth + "}";
    }

}
