package Zoo;


public class Main {
    public static void main(String[] args) {
        ZooSeciruty person = new ZooSeciruty();

        Lion lion = new Lion();
        Snake snake = new Snake();


        person.givethefoodontheanimal(lion);
        person.givethefoodontheanimal(snake);
    }
}
