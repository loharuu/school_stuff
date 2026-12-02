import java.math.BigInteger;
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
    public BigInteger next() {
        BigInteger number = currentFibo.calcNext();
        currentFibo = currentFibo.next();
        return number;
    }
}
