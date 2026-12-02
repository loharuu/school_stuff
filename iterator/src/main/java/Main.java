import java.math.BigInteger;
import java.util.Iterator;

public class Main {
    public static void main(String[] args){
        System.out.println("To stop the program do the ctrl-c"); //jokes on the user, this won't do anything :P
        System.out.println();System.out.println();System.out.println();
        Sequence fibo = new FibonacciSequence(BigInteger.ONE, BigInteger.ONE);
        Iterator<BigInteger> iter = fibo.iterator();
        int i = 0;
        while(iter.hasNext()){
            BigInteger value = iter.next();
            System.out.println("Number: "+value+ ", is negative?: "+value.signum() +", iteration: "+i);
            i++;
        }
    }
}
