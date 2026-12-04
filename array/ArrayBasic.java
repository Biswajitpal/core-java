import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
class ArrayBasic {
    private List<Integer> list;

    // Constructor
    ArrayBasic(int[] arr) {
        list = new ArrayList<>();
        for (int i : arr) {
            list.add(i);
        }
    }

    void display() {
        for (Integer i : this.list) {
            System.out.print(i + "\t");
        }
        System.out.println();
    }
    int getMaxElement() {
        // int max = this.list.get(0);
        // for (Integer i : this.list) {
        //     if (i > max) {
        //         max = i;
        //     }
        // }
        // return max;
        return this.list.stream().max((a,b)->a-b).orElse(0);

    }
    int getMinElement(){
        // int min = this.list.get(0);
        // for (int i : this.list){
        //     if (i < min){
        //         min = i;
        //     }
        // }
        // return min;
        return this.list.stream().min((a,b)->a-b).orElse(0);
    }
    boolean checkArraySorted(){
        boolean ascending = true;
        boolean descending = true;
        for (int i = 0; i < this.list.size() - 1; i++){
            if (this.list.get(i) > this.list.get(i + 1)){
                ascending = false;
            }
            if (this.list.get(i) < this.list.get(i + 1)){
                descending = false;
            }
        }
        return ascending || descending;
        /* boolean ascending = IntStream.range(0, list.size() - 1)
        .allMatch(i -> list.get(i) <= list.get(i + 1));

        boolean descending = IntStream.range(0, list.size() - 1)
                .allMatch(i -> list.get(i) >= list.get(i + 1));

        boolean sorted = ascending || descending; */
    }
    int [] reverseArrayUsingTwoPointer(){
        System.out.println(list);

        int left = 0; int right = list.size()-1;
        while(left < right){
            int rightElement = list.get(right);
            list.set(right,list.get(left));
            list.set(left, rightElement);
            left++;
            right--;
        }
        // return list.stream().mapToInt(Integer::intValue).toArray();
       
        return IntStream.range(0,list.size()).mapToObj(i -> list.get(list.size()-1-i)).mapToInt(Integer::intValue).toArray();
        // return IntStream.range(0,list.size()).mapToObj(i -> list.get(list.size()-1-i)).collect(Collectors.toList());
    }

    void removeDuplicateFromSortedArray(){
        List<Integer> s = list.stream().sorted().collect(Collectors.toList());
        System.out.println(s);
        // for (int i = 0; i < s.size() - 1; i++){
        //     if (s.get(i).equals(s.get(i + 1))){
        //         s.remove(i);
        //         i--;
        //     }
        // }

        s = s.stream().distinct().collect(Collectors.toList());
        
        System.out.println(s);
    }

    
    private void reverseList(int start, int end) {
        while (start < end) {
            int value = list.get(start);
            list.set(start, list.get(end));
            list.set(end, value);
            start++;
            end--;
        }
    }

    // rotated array problem solved by two approach 
    // 1. using temp array
    // 2. reverse array  
    void rotatedArrayKTimesInLeft(int k){
        if (list.isEmpty()) {
            return;
        }
        k = Math.floorMod(k, list.size());
        // System.out.println("Rotating the array " + k + " times.");
        reverseList(0, k-1);
        // System.out.println(list);
        reverseList(k, list.size() - 1);
        // System.out.println(list);
        reverseList(0, list.size() - 1);
        // System.out.println(list);
    }
    void rotatedArrayKTimesInRight(int k){
        if (list.isEmpty()) {
            return;
        }
        k = Math.floorMod(k, list.size());
        k = list.size()-k;
        // System.out.println("Rotating the array " + k + " times.");
        reverseList(0, k - 1);
        // System.out.println(list);
        reverseList(k, list.size()-1);
        // System.out.println(list);
        reverseList(0, list.size() - 1);
        // System.out.println(list);
    }
    List<Integer> moveAllZeroToLeft(List<Integer> list){
        // Stream vs IntStream
        return Stream.concat(list.stream().filter(x -> x == 0), list.stream().filter(x -> x != 0)).toList();

        // Using two pointer, move all zero to right
        
        /* int i = 0; int j = 0;
        int temp;
        while(i < list.size()){
            // if(list.get(i) != 0 ){
            //     temp = list.get(j);
            //     list.set(j, list.get(i));
            //     list.set(i, temp);
            //     j++;
            // }
            // i++;
            

            // move all zero to left without maintain order
            if(i==j){
                i++;
            }
            else if(list.get(i) == 0 && list.get(j) == 0){
                i++;
                j++;
            }else if(list.get(j) == 0){
                j++;
            }else{
                temp = list.get(j);
                list.set(j, list.get(i));
                list.set(i, temp);
                i++;
            }
            System.out.println("i : " + i + " : " + list);
        }
         

        return list;
        */
        // using Extra memory move all zero to right
        // List<Integer> newList = new ArrayList<Integer>();
        // for(int x : list){
        //     if(x != 0){
        //         newList.add(x);
        //     }
        // }
        // for( int i = newList.size(); i<list.size(); i++){
        //     newList.add(0);
        // }

        // return newList;
    }

    public static void main(String[] args) {
        int[] arr = {10, 2, 3, 4, 50, 6, 7, 8, 99};
        ArrayBasic obj = new ArrayBasic(arr);
        List<Integer> newList = obj.moveAllZeroToLeft(new ArrayList<Integer>(List.of(1, 0, 5, 10, 0, 2, 0, 3)));
        System.out.println("New list : " + newList);
        // obj.display();
        // Arrays.stream(arr).forEach(System.out::println); // used to create stream from array
        // obj.list.stream().forEach(System.out::println);  // Used to create stream from Collection
        
        
        // obj.removeDuplicateFromSortedArray();

        // System.out.println("Print array: " + Arrays.toString(arr));

        // obj.rotatedArrayKTimesInLeft(11);
        // obj.rotatedArrayKTimesInRight(11);
        // obj.display();

        // int[] newArr = obj.reverseArrayUsingTwoPointer();
        // System.out.println("Reversed array: " + Arrays.toString(newArr));

        // obj.checkArraySorted();
        // System.out.println("Minimum element: " + obj.getMinElement());
        // System.out.println("Maximum element: " + obj.getMaxElement());
    }
}