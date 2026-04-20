package PrimateData;

public class Test4 {
    public static void main(String[] args) {
        CombatDrone combatDrone = new CombatDrone();
        Robot robot =  combatDrone;

        robot.start();
        CombatDrone secretDrone = (CombatDrone) robot;

        secretDrone.shoot();


    }
}
