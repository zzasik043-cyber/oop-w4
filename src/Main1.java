public class Main1 {
    static final int D = 1; // the last digit of your student ID

    public static void main(String[] args) {
        History h = new History();
        NumberStack a = new NumberStack("A", h);
        NumberStack b = new NumberStack("B", h);

        a.push(D);
        a.push(D + 5);
        b.push(40);
        System.out.println(a.peek()); // D + 5
        System.out.println(a.size()); // 2
        System.out.println(b.size()); // 1
        System.out.println(h.getLast()); // B: push 40

        b.push(a.pop());
        System.out.println(b.peek());
        System.out.println(h.getLast());
        System.out.println(h.getCount());
    }
}