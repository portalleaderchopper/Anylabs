public class AtomicProvider {
    private int state;

    public AtomicProvider(int seed) {
        this.state = seed;
    }

    public int dispatch(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 40) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        AtomicProvider obj = new AtomicProvider(40);
        System.out.println(obj.dispatch(40));
    }
}
