package collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/*
What is ArrayList in Java?
ArrayList in Java is a resizable array implementation of the List interface. It is part of the Java Collections Framework and provides a way to store and manipulate a dynamic collection of elements. Unlike arrays, which have a fixed size, ArrayLists can grow and shrink in size as elements are added or removed.
Key features of ArrayList: 

What is comparator in java?
A Comparator in Java is an interface that defines a method for comparing two objects of a specific type

*/
class Student {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
public class TestArrayList {
    static void defaultArrayList() {
        ArrayList fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add(1, "Banana");
        fruits.add(1, "mango");
        // System.err.println(fruits);
        for (Object el : fruits) {
            System.out.println(el);
        }

        /*ArrayList <String> list = new ArrayList<>(15);
        list.add("Hello");
        list.add("World");
        list.add(1, "new element"); 
        list.set(1, "update element"); 
        // for(int i=0; i<list.size(); i++){
        //     System.out.println(list.get(i));
        // }
        // for (String string : list) {
        //     System.out.println(string);
        // }
        System.out.println(list);
        // System.out.println(list.contains("Hello"));
        // System.out.println(list.remove("World55")); // false
        // System.out.println(list.remove("World")); // true
        List <String> list2 = new ArrayList<>(list);
        list2.add("new element2");
        System.out.println(list2);*/
        List <Integer> nums = new ArrayList<>(List.of(3, 1, 2));
        nums.add(3);
        nums.add(1);
        nums.add(2);
        nums.sort(null); // null is used to sort in natural order
        // System.out.println(nums);
        // Collections.sort(nums); 
        // System.out.println(nums);
        // Collections.sort(nums, Collections.reverseOrder());
        // System.out.println(nums);

        // ArrayList <String> fruits = new ArrayList<>(List.of("Banana", "Apple", "Orange", "Mango", "Grapes", "Pineapple", "Peach", "Strawberry", "Blueberry", "Watermelon", "Kiwi", "Papaya", "Cherry", "Lemon", "Lime", "Coconut", "Avocado", "Raspberry", "Blackberry", "Tangerine"));
        // fruits.sort(new StringLengthComparator());
        // fruits.sort((a,b) -> a.length() - b.length()); // lambda expression to sort by length
        // fruits.sort((a,b) -> a.compareTo(b)); // lambda expression to sort by length
        // System.out.println(fruits);
        List <Integer> numbers = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        for(int x: numbers){
            System.out.println(x);
        }
        int largestNumber = findLargestNumber(numbers);
        // System.out.println("Largest number: " + findLargestNumber(numbers));
    
    }
    static int findLargestNumber(List<Integer> numbers){
        int largest = Integer.MIN_VALUE;
        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }
        return largest;
    }
    static void checkArrayListIsSynchronized(){
        ArrayList<Integer> numbers = new ArrayList<>(List.of(5,6,8,9,10));
        for(int x: numbers){
            System.out.println(x);
            if(x == 8){
                numbers.add(11); // ConcurrentModificationException
            }
        }
        List<Integer> numbers2 = new CopyOnWriteArrayList<>(List.of(5,6,8,9,10));
        for(int x: numbers2){
            System.out.println(x);
            if(x == 8){
                numbers2.add(11); // no ConcurrentModificationException
            }
        }
        Thread t1 = new Thread(() -> {
            try {
                for(int x: numbers){
                    System.out.println(x);
                }
                for(int x: numbers2){
                    System.out.println(x);
                }
                Thread.sleep(100); // Sleep for a short duration to allow t2 to start
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
        });
        Thread t2 = new Thread(() -> {
            try {
                
                Thread.sleep(500); // Sleep for a short duration to allow t1 to start
                numbers.add(11); // ConcurrentModificationException
                numbers2.add(11); // no ConcurrentModificationException
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
        });
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }


    }
    static void comparator(){
        List <Integer> numbers = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        // numbers.sort((a,b) -> a.intValue() - b.intValue());     // lambda
        // System.out.println(numbers);
        
        numbers.sort(null);
        // System.out.println(numbers);

        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Date");
        // fruits.sort(null);
        // System.out.println(fruits.capacity());
        System.out.println(fruits);
        // fruits.sort(new StringLengthComparator());
        fruits.sort((a,b) -> a.length() - b.length()); // lambda expression to sort by length
        System.out.println(fruits);

        Student s1 = new Student("John", 20);
        Student s2 = new Student("Alice", 22);
        Student s3 = new Student("Bob", 19);
        List<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        // students.sort((a,b) -> b.age - a.age); // lambda expression to sort by age
        // Comparator<Student> ageComparator = Comparator.comparing(student -> student.age);
        Comparator<Student> ageComparator =
        Comparator.comparingInt((Student student) -> student.age)
                .reversed()
                .thenComparing(student -> student.name);

        students.sort(ageComparator);


        // for(Student s: students){
        //     System.out.println(s.name + " " + s.age);
        // }

        

    }
    public static void main(String[] args) {
        // defaultArrayList();
        // comparator();
        checkArrayListIsSynchronized();
    }

}
class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String str1, String str2) {
        return -1 * Integer.compare(str1.length(), str2.length());
        // return -1;
    }
}