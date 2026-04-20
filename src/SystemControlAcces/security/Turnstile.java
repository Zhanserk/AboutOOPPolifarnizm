package SystemControlAcces.security;

import SystemControlAcces.cards.Employe;
import SystemControlAcces.cards.Passaible;

public class Turnstile {
    public void checkPass(Passaible card){
        card.useCard();
    }
}
