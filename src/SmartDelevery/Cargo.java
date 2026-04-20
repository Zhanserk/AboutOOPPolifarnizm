package SmartDelevery;

public class Cargo {
    private String description;
    private double weight;


    public Cargo(String description , double weight){
        this.description = description;
        this.weight = weight;


    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }
}
