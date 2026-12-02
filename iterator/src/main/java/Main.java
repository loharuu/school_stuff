import java.util.Iterator;

public class Main {
    public static void main(String[] args){
        System.out.println("To stop the program do the ctrl-c"); //jokes on the user, this won't do anything :P
        System.out.println();System.out.println();System.out.println();
        Sequence fibo = new FibonacciSequence(1, 1);
        Iterator<Integer> iter = fibo.iterator();
        int i = 0;
        while(iter.hasNext()){
            System.out.println("Number: "+iter.next()+ ", iteration: "+i);
            i++;
        }
    }
}
