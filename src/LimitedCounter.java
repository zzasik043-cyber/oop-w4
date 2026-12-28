public class LimitedCounter extends Counter {
    private final int limit;

    public LimitedCounter(int start, int limit) {
        super(start);
        this.limit = limit;
    }

    @Override
    public void increment() {
        if (getValue() < limit) {
            super.increment();
        }
    }

    @Override
    public String toString() {
        return super.toString() + " of " + limit;
    }
}