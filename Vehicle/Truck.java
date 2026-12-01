

public class Truck extends Vehicle {
    private double cargoWeight;

    public Truck(int wheels, double weight, double cargoWeight) {
        super(wheels, weight);
        this.cargoWeight = cargoWeight;
    }

    @Override
    public void describe() {
        System.out.println("A truck hauling " + cargoWeight + " kg.");
    }

    @Override
    public double costPerMile() {
        return super.costPerMile() + (cargoWeight / 500.0);
    }

    @Override 
    public int getCapacity () {
        return (int)cargoWeight;
    }
}
