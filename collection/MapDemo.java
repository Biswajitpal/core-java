package collection;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;

public class MapDemo {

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
        // HashMap not maintain the order of insertion, but LinkedHashMap maintains the order of insertion.
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(4, "Four");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(31, "Thirty One");
        map.put(null, null);

        System.out.println(map.get(null));  // null
        System.out.println(map.get(1)); // One
        System.out.println(map.containsKey(2)); // true
        System.out.println(map.containsValue("Two")); // true

        Set<Integer> keys = map.keySet();

        for (Integer key : keys) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        try{
             for (Map.Entry<Integer, String> entry : entries) {
                if(entry.getValue() != null) {
                    entry.setValue(entry.getValue().toUpperCase());
                }
            }
        }catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify the map while iterating over it.");
        }
       
        System.out.println(map);
        String result = map.remove(31);   // remove function return value
        System.out.println("Removed 31: " + result);
        boolean result2 = map.remove(1,"Two");
        System.out.println(result2);
        System.out.println(map);
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.containsKey(1)); // O(1)


    }
    public static void main(String[] args) {
        // checkThreadSafe();
        defaultFunction();
    }
    
}
