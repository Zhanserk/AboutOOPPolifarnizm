package SmartAutoPark.app;

import SmartAutoPark.models.Taxi;
import SmartAutoPark.models.Truck;
import SmartAutoPark.staff.Mechanic;

public class Main {
    public static void main(String[] args) {
        Mechanic mechanic = new Mechanic();
        Taxi taxi = new Taxi("Cobalt" , 2019);
        Truck truck = new Truck("Fura"  , 2024);

        mechanic.repair(taxi);
        mechanic.repair(truck);
    }
}
