
public class Car extends Vehicle {
    private int passengers;

    public Car(int wheels, double weight, int passengers) {
        super(wheels, weight);
        this.passengers = passengers;
    }

    @Override
    public void describe() {
        System.out.println("A car carrying " + passengers + " passengers.");
    }

    @Override
    public double costPerMile() {
        return super.costPerMile() * 1.1;
    }

    public int getPassengers() {
        return passengers;
    }

    @Override 
    public int getCapacity () {
        return passengers;
    }
}
