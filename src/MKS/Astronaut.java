package MKS;

public class Astronaut extends SpaceObeject implements Repairable{
    public Astronaut(String name , int oxygenLevel){
        super(name , oxygenLevel);

    }

    public void fix(){
        System.out.println("Косманавт " + getName() + " летает  сканфандер");

    }

}
