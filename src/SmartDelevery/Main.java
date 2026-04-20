package SmartDelevery;

public class Main {
    public static void main(String[] args) {
        ElectronicCargo electronicCargo = new ElectronicCargo("Phone " , 10);
        FoodCargo foodCargo = new FoodCargo("KFC" , 5);

        Courier courier = new Courier();

        courier.checkWeight(electronicCargo);
        courier.checkWeight(foodCargo);


        courier.quickCheck(foodCargo);
        courier.quickCheck(electronicCargo);

    }



}
