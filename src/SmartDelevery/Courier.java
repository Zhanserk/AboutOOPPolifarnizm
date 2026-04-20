package SmartDelevery;

public class Courier  {
    public void checkWeight(Cargo box){
        System.out.println("Провераю вес груза "  + box.getDescription() + " . Вес " + box.getWeight() + " кг" );

    }
    public void quickCheck(Trackable item){
        item.getStatus();
    }
}
