package MKS;

public class Engineer {
    public void checkOxygen(SpaceObeject obeject){
        System.out.println("Проверю датчики обьекта " + obeject.getName() + " .Уровень кислорода: "  +  obeject.getOxygenLevel()  + "%");



    }
    public void startRepair(Repairable target){
        target.fix();


    }
}
