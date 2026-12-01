import java.util.ArrayList;

public class AnimalDemo {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Dog("Max", 4, "German Shepherd", true));
        animals.add(new Cat("Luna", 2, true, "Black"));
        animals.add(new Fish("Nemo", 1, "Clownfish", false));

        for (Animal a : animals) {
            a.describe();
        }
    }
}
