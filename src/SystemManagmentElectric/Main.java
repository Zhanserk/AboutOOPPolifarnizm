package SystemManagmentElectric;

public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();
        TV tv = new TV();
        Lamp lamp = new Lamp();

        remote.preesBotton(tv);
        remote.preesBotton(lamp);

    }



}
