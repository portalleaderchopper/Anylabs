public class SmartClient {
    private int state;

    public SmartClient(int seed) {
        this.state = seed;
    }

    public int fetch(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 49) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        SmartClient obj = new SmartClient(49);
        System.out.println(obj.fetch(49));
    }
}
