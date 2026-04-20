package SystemControlAcces.cards;

public class Programmer extends Employe implements Passaible{

    public Programmer(String name){
        super(name);
    }



    public void useCard(){
        System.out.println("Програмист " + getName() + " придложил карту , код скомпилирован  , дверь открыта");


    }
}
