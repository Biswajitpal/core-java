/*
We can use the Arrays.stream() method to convert an array to a stream. Once we have a stream,
 we can perform various operations on it, such as filtering, mapping, and reducing.
 In this example, we filter the even numbers from the array and calculate their sum using the sum() method.

Readability: The code is easy to read and understand, with clear variable names and comments explaining the purpose of each step.
Flexibility: The code can be easily modified to perform different operations on the stream, such as filtering for odd numbers or calculating the product of the numbers.
Parallelism: The code uses parallel streams to improve performance when processing large arrays, which can be beneficial in certain scenarios.
Encapsulation: The code encapsulates the logic for processing the array in a separate method, which can be reused in other parts of the program.

consumer and supplier functions are used in the code to perform operations on the stream. The consumer function is used to print the even numbers to the console, while the supplier function is used to generate random integers for the infinite stream.
The code demonstrates the use of various stream operations, including:

what is stream and how does it work?
Different type of stream operations:
difference between intermediate and terminal operations
Different between stream and collection and parallel stream 

What is the meaning of a terminal operation in a loop?
What are lazy execution and parallel streams in map?
Predicate in map or filter 

parallelStream()
stream()
map()
filter()
sorted((a,b)->a-b)
forEach()
distinct()
limit()
skip()
peak()
max()
count()  --> terminal Operation
collect(collectors.toList())
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ArrayStream {

    static void test(){
        List<Integer> numbers = new ArrayList<>();
        IntStream.range(1, 11).parallel()
                .forEach(e -> numbers.add(e));
        System.out.println(numbers);
    }
    static void createStream(){
        // Using array to create stream
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // Convert the array to a stream and filter even numbers
        IntStream evenNumbers = Arrays.stream(arr)
                .map((n)->n*2);
        // System.out.println(evenNumbers);
        evenNumbers.forEach(System.out::println);

        // Using collection to create stream
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        // Convert the collection to a stream and filter odd numbers
        int sumOfOddNumbers = list.stream()
                .filter(num -> num % 2 != 0)
                .mapToInt(Integer::intValue)
                .sum();
        // System.out.println("Sum of odd numbers: " + sumOfOddNumbers);

        // Using Stream.of() to create a stream
        Stream<String> stringStream = Stream.of("Hello", "World", "from", "Java");
        // stringStream.forEach(System.out::println);

        // Using Stream.iterate() to create an infinite stream
        Stream<Integer> infiniteStream = Stream.iterate(1, n -> n + 1);
        // infiniteStream.limit(10).forEach(System.out::println);

        // Using Stream.generate() to create an infinite stream
        // Stream<String> helloStream = Stream.generate(() -> "hello");
        // helloStream.limit(5).forEach(System.out::println);

        Stream<Integer> intStream = Stream.generate(()->(int) (Math.random()*100)).limit(5);
        // intStream.forEach(System.out::println);
    }
    public static void main(String[] args) {
        // test();
        createStream();
        // IntStream s1 = Arrays.stream(new int[]{1, 2, 3, 4, 5});
        // int s = s1.min().orElse(0);
        // System.out.println(s);
    }
}
