public class Driver {

    public static void main(String[] args) {

        Counter counter = new Counter();

        System.out.println("Current count: " + counter.getCount());

        counter.increment();
        System.out.println("After increment: " + counter.getCount());

        counter.decrement();
        System.out.println("After decrement: " + counter.getCount());

        counter.increaseBy(5);
        System.out.println("After increaseBy(5): " + counter.getCount());

        counter.multiplyBy(3);
        System.out.println("After multiplyBy(3): " + counter.getCount());

        counter.reset();
        System.out.println("After reset: " + counter.getCount());
    }

}
