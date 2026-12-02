import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class ArrayStream {

    static void test(){
        List<Integer> numbers = new ArrayList<>();
        IntStream.range(1, 11).parallel()
                .forEach(e -> numbers.add(e));
        System.out.println(numbers);
    }
    public static void main(String[] args) {
        test();
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // Convert the array to a stream and filter even numbers
        int sumOfEvenNumbers = Arrays.stream(arr)
                .filter(num -> num % 2 == 0)
                .sum();
        // System.out.println("Sum of even numbers: " + sumOfEvenNumbers);
    }
}
