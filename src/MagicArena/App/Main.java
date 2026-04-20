package MagicArena.App;

import MagicArena.PlayLogic.Arena;
import MagicArena.Untity.Hero;
import MagicArena.Untity.Mage;
import MagicArena.Untity.War;

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Batman",500);
        Mage mage = new Mage("Zhanserik " , 450);
        War war = new War("Nurdaulet" , 800);
        Arena arena = new Arena();
        arena.RPG(mage , war);
        arena.RPG(war , mage);




    }
}
