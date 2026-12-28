public class StepCounter extends Counter {
    private final int step;

    public StepCounter(int start, int step) {
        super(start);
        this.step = step;
    }

    @Override
    public void increment() {
        add(step);
    }
}
