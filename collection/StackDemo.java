package collection;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class StackDemo {

     static void checkThreadSafe() {
        Stack<Integer> numbers = new Stack<>();
        System.out.println("Initial capacity: " + numbers.capacity());
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                numbers.push(i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                numbers.push(i);
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Actual size: " + numbers.size());
        System.out.println("Final capacity: " + numbers.capacity());
    }
   static void defaultFunction() {
        Stack<Integer> numbers = new Stack<>();
        numbers.add(1);
        numbers.push(2);
        System.out.println(numbers);
    }
    public static void main(String[] args) {
        // checkThreadSafe();
        defaultFunction();
    }
    
}
