public class SimpleCache {
    private int state;

    public SimpleCache(int seed) {
        this.state = seed;
    }

    public int sync(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 49) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        SimpleCache obj = new SimpleCache(49);
        System.out.println(obj.sync(49));
    }
}
