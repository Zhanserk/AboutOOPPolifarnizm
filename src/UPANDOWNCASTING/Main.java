package UPANDOWNCASTING;

public class Main {
    public static void main(String[] args) {
        Transport t = new Bike();

        t.move();

        Bike b = (Bike) t;
        b.gaz();

    }


}
