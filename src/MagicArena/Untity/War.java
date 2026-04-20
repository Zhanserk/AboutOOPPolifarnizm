package MagicArena.Untity;

public class War extends Hero {
    public War(String name , int health){
        super(name,health);

    }

    @Override
    public void damage(int ataka){
        int actualDamage = ataka - 5;
        System.out.println("ЩИТ воин " + getName()  + "заблокировал 5 урона со свей броней");

        super.damage(actualDamage);

    }

    @Override
    public void heroAtack() {
        System.out.println("Наш " + getName() + " герой сейчас будет тащит ведь у него получается поднятияя уровень одиночку");
    }


}
