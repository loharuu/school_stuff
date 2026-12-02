import java.math.BigInteger;
import java.util.Iterator;

public interface Sequence {
    Iterator<BigInteger> iterator();

    BigInteger calcNext();
    Sequence next();
}
