import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee {
    private String name;
    private double salary;
    private String department;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}
class Transaction {
    private int amount;
    private String name;

    public Transaction(String name, int amount) {
        this.amount = amount;
        this.name = name;
    }

    public int getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return "Transaction{name='" + name +
               "', amount=" + amount + "}";
    }

}
public class Test1 {
    static List<Employee> employees = Arrays.asList(
        new Employee("John", "IT", 50000),
        new Employee("Alice", "HR", 60000),
        new Employee("Bob", "Finance", 55000),
        new Employee("David", "IT", 70000),
        new Employee("Eve", "HR", 70000)
    );

    static List<Transaction> transactions = Arrays.asList(
        new Transaction("shopping", 1000),
        new Transaction("food", 500),
        new Transaction("food", 5000),
        new Transaction("food", 1000),
        new Transaction("travel", 2000),
        new Transaction("travel", 1000),
        new Transaction("entertainment", 800)
    );

    static void moveZeroToRightOfTheArray(int [] arr){
        ArrayList<Integer> nums = new ArrayList<>(List.of(5,3,0, 2, 1,0,8,0));
        List<Integer> result = Stream.concat(
            nums.stream().filter(n -> n != 0),
            nums.stream().filter(n -> n == 0)
        ).toList();

        nums.stream().filter(n -> n % 2 == 1).forEach(System.out::println);
    }
    static void shortMap(int [] arr){
        HashMap<Integer, String> students = new HashMap<>();
        students.put(1, "John");
        students.put(2, "Alice");
        students.put(3, "Bob");
        System.out.println(students.entrySet());
        System.out.println(Map.Entry.comparingByValue());
        Map<Object,Object> sortedMap = students.entrySet()
                .stream()
                // .sorted(Map.Entry.comparingByValue())
                .sorted(Map.Entry.<Integer, String>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
        System.out.println(sortedMap);
    }
    int return7or11(int a){
        // return 7+11-a;
        switch(a){
            case 7:
                return 11;
            case 11:
                return 7;
            default:
                return 0;
        }
    }
    static List<Integer> findDuplicate(int [] arr){
        List<Integer> temp = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            if(temp.contains(arr[i])){
                result.add(arr[i]);
            } else {
                temp.add(arr[i]);
            }
        }
        return result;
    }
    static void checkStreamFunction(){
        ArrayList<Integer> nums = new ArrayList<>(List.of(4,8,5,6,7,20,-10,3,2,1,0));

        // ArrayList<Integer> newList = (ArrayList<Integer>) nums.stream().filter(n->n>2);
        // System.out.println(nums.stream().count());
        // System.out.println(nums.stream().filter(n->n%2==1).collect(Collectors.toSet()));
        // nums.stream().sorted().limit(3).forEach(n->System.out.print(n + " "));
        
        //Find odd numbers in the list and squired of this odd numbers
        List<Integer> oddNumbers = nums.stream().filter(n -> n % 2 == 1).map(n -> n * n).collect(Collectors.toList());
        // System.out.println(oddNumbers);

        // Find second and third elements from the list
        List<Integer> sortedList = nums.stream().skip(1).limit(2).collect(Collectors.toList());
        // System.out.println(sortedList);

        // Find the sum of all elements in the list
        int sum = nums.stream().reduce(0, Integer::sum);
        // System.out.println(sum);
        // System.out.println(Arrays.asList(10,10,10).stream().min(Integer::compareTo).orElse(null));

        // Find the second heightest number in the list
        // int secondHighest = nums.stream().sorted((a, b) -> b - a).skip(1).findFirst().orElse(Integer.MIN_VALUE);

        // System.out.println(nums.stream().sorted((a,b)->b-a).skip(1).limit(1).findFirst().orElse(Integer.MIN_VALUE));

        // divided list into two part event and odd numbers
        Map<Boolean, List<Integer>> partitioned = nums.stream().collect(Collectors.partitioningBy(n->n%2==0));
        // System.out.println(partitioned.get(true).get(1));
        // Stream.concat(nums.stream().filter(n->n%2==0), nums.stream().filter(n->n%2==1)).forEach(System.out::println);

        //find the largest string in list of strings
        List<String> strings = Arrays.asList("apple", "banana", "kiwi", " orange", "grape");
        String largestString = strings.stream().max((s1, s2) -> Integer.compare(s1.length(), s2.length())).orElse(null);
        // System.out.println(largestString);
        System.out.println(strings.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null));


    }
    
    static void flatArrayOfObjects(){
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );

        List<Integer> flattenedList = listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println(flattenedList);

    }
    static String findEmployeeWhoEarnsMaxSalary(){
        List<Employee> employees = Arrays.asList(
                new Employee("John", "IT", 50000),
                new Employee("Alice", "HR", 60000),
                new Employee("Bob", "Finance", 55000)
        );

        String employeeWithMaxSalary = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .map(Employee::getName)
                .orElse(null);

        return employeeWithMaxSalary;

    }
    static void findCommonElementsInTwoArrays(int [] arr1, int [] arr2){
        List<Integer> list1 = Arrays.stream(arr1).boxed().toList();
        List<Integer> list2 = Arrays.stream(arr2).boxed().toList();
        List<Integer> commonElements = list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList());
        System.out.println(commonElements);
    }
    static void findCommonElementsInThreeArrays(int [] arr1, int [] arr2, int [] arr3){
        List<Integer> list1 = Arrays.stream(arr1).boxed().toList();
        List<Integer> list2 = Arrays.stream(arr2).boxed().toList();
        List<Integer> list3 = Arrays.stream(arr3).boxed().toList();
        List<Integer> commonElements = list1.stream()
                .distinct()
                .filter(list2::contains)
                .filter(list3::contains)
                .collect(Collectors.toList());
        System.out.println(commonElements);
    }
    static void findFirstEmployeeWhoEarnsMoreThen50000(){
        
         Map<Integer, Long> frequency = Arrays.stream(new int[]{1, 2, 3, 2, 4, 5, 4})
                .boxed()
                .collect(Collectors.groupingBy(
                        n -> n,
                        Collectors.counting()
                ));

        List<Employee> filteredAndSortedEmployees = employees.stream()
            .filter(e -> e.getSalary() > 50000)
            .sorted((emp1, emp2) -> {
                int salaryComparison = Double.compare(emp2.getSalary(), emp1.getSalary());
                if (salaryComparison != 0) {
                    return salaryComparison; // Sort by salary in descending order
                } else {
                    return emp1.getName().compareTo(emp2.getName()); // If salaries are equal, sort by name
                }
            })
            // .sorted(
            //     Comparator.comparingDouble(Employee::getSalary)
            //         .reversed()
            //         .thenComparing(Employee::getName)
            // )
            .collect(Collectors.toList());
        filteredAndSortedEmployees.forEach(e -> System.out.println(e.getName() + " from " + e.getDepartment() + " department with salary " + e.getSalary()));

/* 
        String employeeName = employees.stream()
            .filter(e -> e.getSalary() > 50000)
            .sorted(
                Comparator.comparingDouble(Employee::getSalary)
                    .reversed()
                    .thenComparing(Employee::getName)
            )
            // .sorted(Comparator.comparingDouble(emp -> -1*emp.getSalary())) // reverse order to get the highest salary first
            // .sorted(Comparator.comparingDouble(Employee::getSalary))
            // .sorted((e1, e2) -> {
            //     if (e1.getSalary() < e2.getSalary()) {
            //         return 1; // e1 should come after e2
            //     } else if (e1.getSalary() > e2.getSalary()) {
            //         return -1; // e1 should come before e2
            //     } else {
            //         return e1.getName().compareTo(e2.getName()); // If salaries are equal, sort by name
            //     }
            // }) // Sort in descending order of salary
            .findFirst()
                // .map(employee -> Map.entry(employee.getDepartment(), employee))
                .map(e -> e.getName() + " from " + e.getDepartment() + " department with salary " + e.getSalary())
                .orElse(null);

            System.out.println("First employee who earns more than 50,000: " + employeeName); */
    }
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "HR", 60000),
            new Employee("Bob", "IT", 70000),
            new Employee("Charlie", "IT", 80000)
        );

        // Reduce to calculate the total salary of all employees.
        // its and thread safe operation because we are using parallelStream and reduce method is associative and commutative.
        
        double totalSalary = employees.parallelStream().map(e -> e.getSalary()).reduce(0.0, Double::sum);
        System.out.println("Total salary: " + totalSalary);

        // findCommonElementsInTwoArrays(new int[]{1, 2, 3, 4, 5}, new int[]{4, 5, 6, 7, 8});
        // findCommonElementsInThreeArrays(new int[]{1, 2, 3, 4, 5,6}, new int[]{4, 5, 6, 7, 8}, new int[]{4, 5, 9, 10, 11});
        // flatArrayOfObjects();
        // employees.forEach(e ->System.out.println(e.getName() + " from " + e.getDepartment() + " department with salary " + e.getSalary()   ));

        // Set<String> set = employees.stream().map(e -> e.getName()).collect(Collectors.toSet());
        // System.out.println(set);

        // employees.stream().map(e -> e.getName()).forEach(System.out::println);


        // new Test1();
        // System.out.println(new Test1().return7or11(11));
        // System.out.println(Test1.findDuplicate(new int[]{1, 2, 3, 2, 4, 5, 4}));

        // Test1.checkStreamFunction();
        // System.out.println(Test1.findEmployeeWhoEarnsMaxSalary());

        // Test1.findFirstEmployeeWhoEarnsMoreThen50000();
        Map<String, Long> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        // System.out.println(employeesByDepartment);

        Map<String, Integer> totalSalaryByDepartment = transactions.stream()
                .collect(Collectors.groupingBy(t -> t.getName(), Collectors.summingInt(t1->t1.getAmount())));

        // System.out.println(totalSalaryByDepartment);

        Map<String, Double> averageAmount = transactions.stream()
                .collect(Collectors.groupingBy(t-> t.getName(), Collectors.averagingInt(t1->t1.getAmount())));
        // System.out.println(averageAmount);


        Map<String,Optional<Transaction>> maxAmountMap = transactions.stream()
            .collect(Collectors.groupingBy(t-> t.getName(), Collectors.maxBy(Comparator.comparingInt(t -> t.getAmount()))));

        // System.out.println(maxAmountMap);

        Map<String, String> employeesNameByDepartment = employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(), Collectors.mapping(Employee::getName, Collectors.joining(", "))));
       
        // System.out.println(employeesNameByDepartment);
        int result = Arrays.asList(10, 20, 30).stream()
        .collect(Collectors.collectingAndThen(
                Collectors.filtering(e -> e > 15, Collectors.toList()),
                list -> list.size() > 0 ? list.stream().mapToInt(Integer::intValue).sum() : null
        )) ;

        String names = employees.stream().collect(Collectors.mapping(emp -> emp.getName(), Collectors.joining(", ")));
        // System.out.println(names);
        // maxAmountMap.forEach((name, transactionOptional) ->
        //     transactionOptional.ifPresent(System.out::println));

    }


}