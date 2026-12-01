import java.util.ArrayList;

public class Show {
    public static void main(String[] args) {
        ArrayList<Performer> lineup = new ArrayList<>();

        lineup.add(new Musician("John", 25, "Guitar", "Rock"));
        lineup.add(new Athlete("Mike", 22, "Basketball", "Eagles"));
        lineup.add(new Speaker("Sarah", 35, "Technology", 30));
        lineup.add(new Musician("Alex", 28, "Piano", "Jazz"));
        lineup.add(new Athlete("David", 24, "Soccer", "Tigers"));

        for (Performer p : lineup) {
            p.perform();
        }
    }
}
