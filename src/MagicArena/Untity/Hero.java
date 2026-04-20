package MagicArena.Untity;

public class Hero implements Damageable {
    private String name;
    private int health;

    public Hero(String name, int health) {
        this.health = health;
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public void damage(int ataka) {
        this.health = this.health - ataka;
        if (this.health <= 0) {
            System.out.println("Этот герой умер он был героем это атака был слишком для него ведь он получил удар " + ataka);
            return;
        }
        System.out.println("Наш герой " + name + " получил вот такой уровень при притиствание " + ataka + " теперь у него остолько вот столько запаса здоровие " + this.health);
    }


    public void heroAtack() {
        System.out.println("Наш герой будет атаковать сейчас он делает очень хороший атаку прям сейчас ");

    }
}



