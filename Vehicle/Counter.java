

public class Counter {
    private static int totalCreated = 0;
    private int myId;

    public Counter() {
        totalCreated++;
        myId = totalCreated;
    }

    public int getId() {
        return myId;
    }

    public static int getTotalCreated() {
        return totalCreated;
    }

    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();
        Counter d = new Counter();
        Counter e = new Counter();

        System.out.println("a.id = " + a.getId());
        System.out.println("b.id = " + b.getId());
        System.out.println("c.id = " + c.getId());
        System.out.println("b.id = " + d.getId());
        System.out.println("c.id = " + e.getId());
        System.out.println("Total created: " + Counter.getTotalCreated());

        System.out.println(MathUtils.max(7,8));
        System.err.println(MathUtils.factorial(6));
    }
}
