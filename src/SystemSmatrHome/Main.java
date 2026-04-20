package SystemSmatrHome;

import Zoo.Lion;

public class Main {
    public static void main(String[] args) {
        RemoteControl remoteControl = new RemoteControl();
        TV tv = new TV();
        AirConfitioner airConfitioner = new AirConfitioner();
        Light light = new Light();

        remoteControl.preessButton(airConfitioner);
        remoteControl.preessButton(light);
        remoteControl.preessButton(tv);

    }
}
