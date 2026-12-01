public class Motorcycle extends Vehicle {
    private int horsepower;

    public Motorcycle(int hp, int wheels, int weight) {
        super(wheels, weight);
        horsepower = hp;
    }

    @Override
    public void describe() {
        System.out.println("A Motorcycle with " + horsepower + " horsepower.");
    }

    @Override
    public double costPerMile() {
        return super.costPerMile() * 0.9;
    }

    @Override 
    public int getCapacity() {
        return 1;
    }
}
