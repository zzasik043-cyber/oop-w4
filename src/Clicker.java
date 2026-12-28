public class Clicker {
    public void click(Counter c, int times) {
        for (int i = 0; i < times; i++) c.increment();
    }
}
