package SmartAutoPark.models;

public class Taxi extends Vehicle{
    public Taxi(String brand , int year){
        super(brand,year);
    }


    @Override
    public void drive(){
        System.out.println("Такси везет его бренд " +brand + " везет клиента");
    }
}
