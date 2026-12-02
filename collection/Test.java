package collection;
import java.util.*;

public class Test {
    public static void main(String[] args) {
        System.out.println("Hello World1!");
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("name");
        list.add("test");
        System.err.println(list);
        list.removeLast();
        System.err.println(list);
        System.out.print(list.hashCode());
    }
}
