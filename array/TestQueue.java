
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
public class TestQueue {
    void queueExample() {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        System.out.println("Queue: " + queue);

        int removedElement = queue.remove();
        System.out.println("Removed Element: " + removedElement);
        System.out.println("Queue after removal: " + queue);

        int peekedElement = queue.peek();
        System.out.println("Peeked Element: " + peekedElement);
        queue.add(4);
        System.out.println("Queue after adding 4: " + queue);
    }

    // ArrayDeque is generally faster and uses less memory than LinkedList for queue/deque operations.
    void queueExampleUsingArrayDeque() {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println("Queue: " + queue);

        int removedElement = queue.remove();
        System.out.println("Removed Element: " + removedElement);
        System.out.println("Queue after removal: " + queue);

        int peekedElement = queue.peek();
        System.out.println("Peeked Element: " + peekedElement);
        queue.add(40);
        System.out.println("Queue after adding 40: " + queue);
        queue.offer(50);
        System.out.println("Queue after offering 50: " + queue);
        queue.offerFirst(9);
        queue.offerLast(60);
        queue.addFirst(8);
        queue.addLast(65);
        System.out.println("Queue after all operations: " + queue);
        /*
            addFirst() throws an exception if insertion fails.
            offerFirst() returns false if insertion fails.
            addLast() throws an exception if insertion fails.
            offerLast() returns false if insertion fails.
            
            Method	Empty Deque
            removeFirst()	Throws NoSuchElementException
            removeLast()	Throws NoSuchElementException
            pollFirst()	Returns null
            pollLast()	Returns null
            
            size()	Number of elements
            isEmpty()	Check whether empty
            contains(value)	Check whether an element exists
            removeFirstOccurrence(value)	Remove first matching occurrence
            removeLastOccurrence(value)	Remove last matching occurrence
            clear()	Remove all elements
            iterator()	Iterate from front to rear
            descendingIterator()	Iterate from rear to front
            toArray()	Convert to an array
        */

    }
    public static void main(String[] args) {
        TestQueue queueExample = new TestQueue();
        // queueExample.queueExample();
        queueExample.queueExampleUsingArrayDeque();
    }
}
