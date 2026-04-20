package SmartDelevery;

import SystemSmatrHome.Electronic;

public class ElectronicCargo extends  Cargo implements  Trackable{
    public ElectronicCargo (String description , double weight){
        super(description , weight);

    }
    public void getStatus(){
        System.out.println("Электроникак в защитной упоковке , в пути");

    }

}
