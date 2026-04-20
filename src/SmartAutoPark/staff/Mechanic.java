package SmartAutoPark.staff;

import SmartAutoPark.models.Vehicle;

public class Mechanic {
    public void repair(Vehicle version){
        System.out.println("Механик взял в ремонт: " + version.brand + " (" + version.getYear() + " года)");
        version.checkEngine();
        version.drive();

    }
}
