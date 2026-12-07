public class SmartClient {
    private int state;

    public SmartClient(int seed) {
        this.state = seed;
    }

    public int handle(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 28) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        SmartClient obj = new SmartClient(28);
        System.out.println(obj.handle(28));
    }
}
