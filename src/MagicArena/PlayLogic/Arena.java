package MagicArena.PlayLogic;

import MagicArena.Untity.Hero;

public class Arena {
    public void RPG(Hero attacker , Hero blocker){
        attacker.heroAtack();
        blocker.damage(120);



    }

}
