package Game;

public class Main {
    public static void main(String[] args) {
        Staff s = new Director();

        s.work();

        Director d = (Director) s;
        d.dismiss();




    }
}
