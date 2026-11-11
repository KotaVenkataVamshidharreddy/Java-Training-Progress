public class BoundedCounter {
    private final int minimum;
    private final int maximum;
    private int count;

    BoundedCounter(int minimum, int maximum) {
        if (minimum > maximum) {
            throw new IllegalArgumentException("Minimum cannot exceed maximum.");
        }
        this.minimum = minimum;
        this.maximum = maximum;
        this.count = minimum;
    }

    public void increment() {
        if (count < maximum) {
            count++;
        }
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        BoundedCounter counter = new BoundedCounter(0, 3);
        counter.increment();
        counter.increment();
        System.out.println(counter.getCount());
    }
}
