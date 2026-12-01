public class Musician extends Performer{
    private String instrument;
    private String genre;

    public Musician (String name, int age, String instrument, String genre) {
        super(name, age);
        this.instrument = instrument;
        this.genre = genre;
    }

    @Override 
    public void perform() {
        System.out.println(name + " plays " + instrument + " music in the " + genre + " genre.");
    }
    
}
