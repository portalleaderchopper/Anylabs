public class HybridMonitor {
    private int state;

    public HybridMonitor(int seed) {
        this.state = seed;
    }

    public int render(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 45) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        HybridMonitor obj = new HybridMonitor(45);
        System.out.println(obj.render(45));
    }
}
