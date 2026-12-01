

public class Vehicle {
    protected int wheels;
    protected double weight;

    public Vehicle(int wheels, double weight) {
        this.wheels = wheels;
        this.weight = weight;
    }

    public void describe() {
        System.out.println("A vehicle with " + wheels + " wheels.");
    }

    public double costPerMile() {
        return weight / 1000.0;
    }

    public int getCapacity() {
        return 0;
    }

}
