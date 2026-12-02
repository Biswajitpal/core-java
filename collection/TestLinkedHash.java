package collection;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TestLinkedHash {
 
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
