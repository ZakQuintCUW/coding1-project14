public class Athlete extends Performer{
    String sport;
    String team;

    public Athlete (String name, int age, String sport, String team) {
        super(name, age);
        this.sport = sport;
        this.team = team;
    }

    @Override 
    public void perform () {
        System.out.println(name + " performs in " + sport + " for " + team + ".");
    }
}
