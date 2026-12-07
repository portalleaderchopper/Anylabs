public class StreamManager {
    private int state;

    public StreamManager(int seed) {
        this.state = seed;
    }

    public int fetch(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 83) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        StreamManager obj = new StreamManager(83);
        System.out.println(obj.fetch(83));
    }
}
