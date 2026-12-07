public class StreamContext {
    private int state;

    public StreamContext(int seed) {
        this.state = seed;
    }

    public int encode(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 68) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        StreamContext obj = new StreamContext(68);
        System.out.println(obj.encode(68));
    }
}
