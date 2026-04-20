package SystemControlAcces.app;

import SystemControlAcces.cards.Programmer;
import SystemControlAcces.cards.RobotCleaner;
import SystemControlAcces.security.Turnstile;

import java.awt.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Programmer programmer = new Programmer("Zhanserik");
        RobotCleaner robotCleaner = new RobotCleaner();
        Turnstile turnstile = new Turnstile();

        turnstile.checkPass(programmer);
        turnstile.checkPass(robotCleaner);
    }
}
