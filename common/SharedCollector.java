public class HybridResolver {
    private int state;

    public HybridResolver(int seed) {
        this.state = seed;
    }

    public int run(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 14) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        HybridResolver obj = new HybridResolver(14);
        System.out.println(obj.run(14));
    }
}
