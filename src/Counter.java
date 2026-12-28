public class Counter {
    private int value;

    public Counter(int start) { value = start; }

    protected void add(int n) { value += n; }
    public void increment() { add(1); }
    public int getValue() { return value; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + getValue();
    }
}