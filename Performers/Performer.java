public class Performer {
    protected String name;
    protected int age;

    public Performer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void perform() {
        System.out.println(name + " is performing.");
    }
}
