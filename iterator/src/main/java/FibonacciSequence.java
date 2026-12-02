import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class FibonacciSequence implements Iterable<Integer>, Sequence{
    private Integer prevNumber;
    private Integer number;
    private Integer calcNumber;

    public FibonacciSequence(Integer prevNumber, Integer number) {
        this.prevNumber = prevNumber;
        this.number = number;
    }


    @Override
    public int calcNext(){
        this.calcNumber = number + prevNumber;
        return this.calcNumber;
    }

    @Override
    public Sequence next() {
        return new FibonacciSequence(number, calcNumber);
    }

    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(this);
    }
}
// i think this is most sensible place to calculate next number