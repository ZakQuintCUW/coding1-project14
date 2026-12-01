
import java.util.ArrayList;

public class FleetDemo {
    public static void inspect(Vehicle v) {
        v.describe();
    }
    
    public static void main(String[] args) {
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car(4, 1200, 5));
        fleet.add(new Truck(6, 3500, 2000));
        fleet.add(new Vehicle(2, 200));
        fleet.add(new Motorcycle(161, 2, 190));

        for (Vehicle v : fleet) {
            v.describe();
            System.out.println("  Cost per mile: $" + v.costPerMile());
        }

        for (Vehicle v : fleet) {
            System.out.println(v.getCapacity());
        }

        inspect(new Car(4,1160,4));
    }

    // No delete loop. No virtual destructor. The GC handles it.
}
