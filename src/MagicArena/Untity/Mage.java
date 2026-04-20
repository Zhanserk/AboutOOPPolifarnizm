package MagicArena.Untity;

public class Mage extends Hero  {
    public Mage(String name, int health) {
        super(name, health);


    }

    @Override
    public void heroAtack() {
        System.out.println(" Наш "  + getName() +  " маг так атаковал что сейчас будет очень большой котун джутсу");
    }


}


