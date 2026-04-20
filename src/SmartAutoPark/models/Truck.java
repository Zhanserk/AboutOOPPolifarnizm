package SmartAutoPark.models;

public class Truck extends Vehicle{
    public Truck(String brand , int year){
        super (brand,year);
    }

    @Override
    public void drive(){
        System.out.println("Грузовик  " +brand + " везет 100 тонуу груза ");
    }


}
