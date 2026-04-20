package SmartDelevery;

public class FoodCargo extends  Cargo implements Trackable{
    public FoodCargo(String description , double weight){
        super(description , weight);
    }

    public void getStatus(){
        System.out.println("Продукты в холодильнике , едит на склад ");

    }
}
