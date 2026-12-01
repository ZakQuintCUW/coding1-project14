public class Dog extends Animal {
    private String breed;
    private boolean isTrained;

    public Dog (String name, int age, String breed, boolean isTrained) {
        super(name, age);
        this.breed = breed;
        this.isTrained = isTrained;
    }

    @Override 
    public void describe() {
        System.out.println(name + " is a(n) " + breed + " dog.");
    }
}
