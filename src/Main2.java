public class Main2 {
    static final int D = 1; // the last digit of your student ID

    public static void main(String[] args) {
        Counter c = new Counter(D);
        StepCounter s = new StepCounter(D, 10);
        LimitedCounter l = new LimitedCounter(D, D + 3);

        c.increment();
        s.increment();
        l.increment();
        System.out.println(c); // Counter: (D + 1)
        System.out.println(s); // StepCounter: (D + 10)
        System.out.println(l); // LimitedCounter: (D + 1) of (D + 3)

        Clicker clicker = new Clicker();
        clicker.click(c, 5);
        clicker.click(s, 5);
        clicker.click(l, 5);
        System.out.println(c);
        System.out.println(s);
        System.out.println(l);
    }
}