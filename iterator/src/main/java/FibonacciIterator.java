import java.util.Iterator;

public class FibonacciIterator implements Iterator{
    private Sequence currentFibo;

    public FibonacciIterator(FibonacciSequence fibo) {
        this.currentFibo = fibo;
    }


    @Override
    public boolean hasNext() {
        return currentFibo != null;
    }

    @Override
    public Object next() {
        int number = currentFibo.calcNext();
        currentFibo = currentFibo.next();
        return number;
    }
}
