package SmartAutoPark.models;

public class Vehicle implements Serviceable {
    public String brand;
    private int year;

    public Vehicle(String brand , int year){
        this.brand = brand;
        this.year = year;

    }

    public int getYear() {
        return year;
    }
    public void checkEngine(){
        System.out.println("Двигатель транпорта проверен ");
    }
    public void drive(){
        System.out.println("Транспорт едет все работтает");
    }

}
