// deque import queue<> print random number in queue
import java.util.*;
public class program4 {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            deque.add(rand.nextInt(100));
        }
        System.out.println("Random numbers in deque: " + deque);
    }
}


