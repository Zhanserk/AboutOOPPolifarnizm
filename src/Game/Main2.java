package Game;

public class Main2 {
    public static void main(String[] args) {
        Doctor doctor = new Surgeon();

        doctor.heal();

        Surgeon surgeon = (Surgeon) doctor;
        surgeon.operate();

    }
}
