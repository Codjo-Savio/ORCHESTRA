public class Accord {
    private final int[] pitches;
    private final int velocity;
    private final int duration;

    public Accord(int[] pitches, int velocity, int duration) {
        this.pitches = pitches;
        this.velocity = velocity;
        this.duration = duration;
    }

    public int[] getPitches() {
        return pitches;
    }

    public int getVelocity() {
        return velocity;
    }

    public int getDuration() {
        return duration;
    }

    public static Accord silence(int duration) {
        return new Accord(new int[]{}, 0, duration);
    }

}
