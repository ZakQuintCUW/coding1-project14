public class Cat extends Animal {
    private boolean indoor;
    private String color;

    public Cat(String name, int age, boolean indoor, String color) {
        super(name, age);
        this.indoor = indoor;
        this.color = color;
    }

    @Override 
    public void describe () {
        System.out.println(name + " is a(n) " + color + " cat.");
    }
}
