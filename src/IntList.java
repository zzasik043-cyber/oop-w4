public class IntList {
    private int[] data = new int[100];
    private int size;

    public void add(int x) { data[size++] = x; }
    public int get(int i) { return data[i]; }
    public void set(int i, int x) { data[i] = x; }
    public int removeLast() { return data[--size]; }
    public int size() { return size; }
}
