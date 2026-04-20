package MKS;

import SystemControlAcces.cards.Employe;

public class Main {
    public static void main(String[] args) {
        Engineer zhanserik = new Engineer();
        Astronaut astronaut = new Astronaut("Nurdaulet"  , 450);
        OxygenStation oxygenStation = new OxygenStation();

        zhanserik.checkOxygen(astronaut);
        zhanserik.startRepair(astronaut);
        zhanserik.startRepair(oxygenStation);




    }
}
