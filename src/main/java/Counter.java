public class Counter {

    private int count;

    public Counter() {
        this.reset();
    }

    public void reset() {
        count = 0;
    }

    public void increment() {
        count++;
    }

    public void increaseBy(int i) {
        count += i;
    }

    public void decrement() {
        count--;
    }

    public void decreaseBy(int i) {
        count -= i;
    }

    public void multiplyBy(int i) {
        count = count * i;
    }

    public void triple() {
        int i = 3;
        multiplyBy(i);
    }

    public void powerBy(int i) {
        count = (int) Math.pow(count, i);
    }

    public void square() {
        count = count * count;
    }

    public boolean isCountEven() {
        return count % 2 == 0;
    }

    public int getCount() {
        return count;
    }

}
