public class History {
    private int count;
    private String last = "empty";

    public void write(String message) {
        last = message;
        count++;
    }

    public int getCount() { return count; }
    public String getLast() { return last; }
}
