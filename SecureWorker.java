public class LiteContext {
    private int state;

    public LiteContext(int seed) {
        this.state = seed;
    }

    public int build(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 32) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        LiteContext obj = new LiteContext(32);
        System.out.println(obj.build(32));
    }
}
