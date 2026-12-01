public class Animal {
     String name;
     int age;
    
    public Animal (String name, int age) {
        this.age = age;
        this.name = name;
    }

    public void describe () {
        System.out.println(name + " is an animal");
    }
}
