// Target Interface
interface BeatModel {
    void on();
    void off();
    int getBPM();
}

// Adaptee
class HeartModel {
    private int rate = 72;
    int getHeartRate() { return rate; }
    void inc() { rate += 5; System.out.println("Heart rate: " + rate); }
    void dec() { rate -= 5; System.out.println("Heart rate: " + rate); }
}

// Adapter
class HeartAdapter implements BeatModel {
    private HeartModel heart;
    HeartAdapter(HeartModel h) { heart = h; }
    public void on() { System.out.println("Heart monitor ON"); }
    public void off() { System.out.println("Heart monitor OFF"); }
    public int getBPM() { return heart.getHeartRate(); }
}

// Client
public class s11q1 {
    public static void main(String[] args) {
        HeartModel heart = new HeartModel();
        BeatModel beat = new HeartAdapter(heart);

        beat.on();
        System.out.println("BPM: " + beat.getBPM());
        heart.inc();
        System.out.println("BPM via adapter: " + beat.getBPM());
        heart.dec();
        beat.off();
    }
}

