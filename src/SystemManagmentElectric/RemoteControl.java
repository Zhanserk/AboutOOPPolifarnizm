package SystemManagmentElectric;

public class RemoteControl {
     public void preesBotton(Device d){
         System.out.println("Нажали на кнопку на пульте");
         d.turnOn();
     }
}
