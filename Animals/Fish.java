public class Fish extends Animal {
    private String species;
    private boolean freshwater;
    
    public Fish(String name, int age, String species, boolean freshwater) {
        super(name, age);
        this.species = species;
        this.freshwater = freshwater;
    }

    @Override 
    public void describe() {
        System.out.println(name + " is a(n) " + species + ".");
    }
}
