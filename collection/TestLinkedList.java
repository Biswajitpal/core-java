package collection;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TestLinkedList {
    private int a = 10;
    int b = 20;
    protected int c = 30;
    public int d = 40;

    static void checkThreadSafe() {
        List<Integer> numbers = new LinkedList<>();
        // List<Integer> numbers = new CopyOnWriteArrayList<>();  // this is used for thread safety, but it is not recommended to use it in production code.
        // List<Integer> numbers = Collections.synchronizedList(new LinkedList<>());  // this is used for thread safety, but it is not recommended to use it in production code.

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                numbers.add(i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                numbers.add(i);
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
    }
    public static void main(String[] args) {
        // checkThreadSafe();
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Apple");
        linkedList.add("Mango");
        linkedList.add("Banana");
        System.out.println(linkedList);

        LinkedList<Integer> numbers = new LinkedList<>(List.of(3, 1, 2));
        // System.out.println(numbers);
    }

}
