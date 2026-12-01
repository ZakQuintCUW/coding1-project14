public class Speaker extends Performer{
    private String topic;
    private int duration;

    public Speaker(String name, int age, String topic, int duration) {
        super(name, age);
        this.topic = topic;
        this.duration = duration;
    }

    @Override
    public void perform() {
        System.out.println(name + " gives a " + duration + "-minute presentation about " + topic + ".");
    }
}
