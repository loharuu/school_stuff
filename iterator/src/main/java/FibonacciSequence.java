import java.math.BigInteger;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class FibonacciSequence implements Iterable<BigInteger>, Sequence{
    private BigInteger prevNumber;
    private BigInteger number;
    private BigInteger calcNumber;

    public FibonacciSequence(BigInteger prevNumber, BigInteger number) {
        this.prevNumber = prevNumber;
        this.number = number;
    }


    @Override
    public BigInteger calcNext(){
        this.calcNumber = number.add(prevNumber);
        return this.calcNumber;
    }

    @Override
    public Sequence next() {
        return new FibonacciSequence(number, calcNumber);
    }

    @Override
    public Iterator<BigInteger> iterator() {
        return new FibonacciIterator(this);
    }
}
// i think this is most sensible place to calculate next number