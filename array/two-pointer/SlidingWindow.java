/*
1. Origin of sliding window technique is from two pointer technique.
2. Identity
3. Type of Sliding Window
    a. Fixed Size Sliding Window
    b. Variable Size Sliding Window  (using map, list)

Intermediate – Fixed-size Sliding Window

No.	Problem	Main concept
1	Maximum of all subArrays of size K	Deque
2	Minimum of all subArrays of size K	Deque
3	First non-repeating character in every window	HashMap
4	Count distinct elements in every window	HashMap
5	Find all anagrams of a pattern in a string	Frequency
6	Check whether a permutation of a string exists	Frequency
7	Find all occurrences of an anagram	Frequency
8	Maximum sum of distinct elements in a window	HashSet
9	Maximum sum of subArray of size K with unique elements	HashSet
10	Sliding window median	Two heaps

Variable-size Sliding Window – Arrays

No.	Problem	Main concept
1	Smallest subArray with sum ≥ K	Two pointers
2	Longest subArray with sum ≤ K (positive elements)	Two pointers
3	Longest subArray with sum exactly K (positive elements)	Two pointers
4	Longest subArray with at most K zeros	Two pointers
5	Maximum consecutive ones	Two pointers
6	Maximum consecutive ones III	Two pointers
7	Longest subArray with at most K distinct elements	HashMap
8	Longest subArray with exactly K distinct elements	HashMap
9	Count subArrays with at most K distinct elements	HashMap
10	Count subArrays with exactly K distinct elements	HashMap

Variable-size Sliding Window – Strings

No.	Problem	Main concept
1	Longest substring without repeating characters	HashSet
2	Longest substring with at most K distinct characters	HashMap
3	Longest substring with exactly K distinct characters	HashMap
4	Minimum window substring	HashMap
5	Longest repeating character replacement	Frequency
6	Smallest window containing all characters of another string	Frequency
7	Longest substring containing at most two distinct characters	HashMap
8	Count substrings containing all three characters a, b, c	Two pointers
9	Number of substrings with no repeated characters	HashSet
10	Longest substring after replacing at most K characters	Frequency

Advanced Sliding Window problems
No.	Problem	Main concept
1	Minimum window substring	Frequency + two pointers
2	Sliding window maximum	Monotonic Deque
3	Sliding window median	Two heaps
4	Count subArrays with exactly K different integers	At most K − at most K−1
5	SubArrays with product less than K	Two pointers
6	Minimum size subArray sum	Variable window
7	Maximum points you can obtain from cards	Fixed window / complement
8	Fruit into baskets	At most two distinct
9	SubArrays with bounded maximum	Two pointers
10	Number of subArrays with sum exactly K	Prefix sum + HashMap
11	Longest well-performing interval	Prefix sum + monotonic stack
12	Shortest subArray with sum at least K, allowing negative numbers	Prefix sum + monotonic Deque
*/

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class SlidingWindow {
    private int maxWindowSum(int[] arr, int windowSize){
        int i = 0;
        int j = 0; 
        int windowSum = 0;  // if all value are negative then its create problem
        int currentSum = 0;

        while(i<arr.length){
            if(i<windowSize){
                windowSum += arr[i]; // solved this way
                currentSum = windowSum;
            }else{
                currentSum = currentSum + arr[i] - arr[j];
                if(windowSum < currentSum){
                    windowSum = currentSum;
                }
                // System.out.println("Total: " + i +" : " + arr[i] + " ==> " + j + " : " + arr[j] + " --> " + windowSum + " && " + currentSum);
                j++;
            }
            i++;
        }
        return windowSum;
    }

    private int maxWindowSum2(int[] arr, int windowSize){
        int i = 0;
        int j = 0; 
        int windowSum = 0;  // if all value are negative then its create problem
        int currentSum = 0;

        while(i<arr.length){
            currentSum += arr[i];
            if(i>=windowSize-1){
                if(windowSum < currentSum){
                    windowSum = currentSum;
                }
                currentSum -= arr[j];
                j++;
            }
            i++;
        }
        return windowSum;
    }
    private int[] returnFirstNegativeNumberInWindowUsingTempArray(int[] arr, int windowSize){
        
        int i = 0;
        int j = 0;
        List<Integer> temp = new ArrayList<>();
        int[] result = new int[arr.length - windowSize + 1];
        while(i<arr.length){
            if(arr[i] < 0){
                temp.add(i);
            }
            if(i >= windowSize-1){
                while(!temp.isEmpty() && temp.get(0) < j){
                    temp.remove(0);
                }
                if(!temp.isEmpty()){                    
                    System.out.println("Temp: " + j + " : " + temp + " : " + arr[temp.get(0)] );
                    result[j] = arr[temp.get(0)];
                }else{
                    result[j] = 0;
                }
                j++;
            }
            i++;
        }
        return result;
    }

    private int[] returnFirstNegativeNumberInWindow(int[] arr, int windowSize) {

        if (arr == null || windowSize <= 0 || windowSize > arr.length) {
            return new int[0];
        }
        Queue<Integer> queue = new ArrayDeque<>();
        int[] result = new int[arr.length - windowSize + 1];
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            // Store index of negative numbers
            if (arr[i] < 0) {
                queue.offer(i);
            }
            // Remove negative numbers outside current window
            while (!queue.isEmpty() && queue.peek() <= i - windowSize) {
                queue.poll();
            }
            // Process window once its size reaches K
            if (i >= windowSize - 1) {
                if (!queue.isEmpty()) {
                    result[j++] = arr[queue.peek()];
                } else {
                    result[j++] = 0;
                }
            }
        }
        return result;
    }
    public static void main(String args[]){

        int [] arr = new int[] {5,10,20,1,2,3,2,7,6,9};
        SlidingWindow sw = new SlidingWindow();
        int maxSum = sw.maxWindowSum(arr, 3);
        System.out.println("Max Sum : " + maxSum);
        int[] newArr = sw.returnFirstNegativeNumberInWindow(new int[] {12,-1,-7,8,-15,30,16,28,-2},3);
        System.out.println("print : "+ Arrays.toString(newArr));
        // int[] tempArr = sw.returnFirstNegativeNumberInWindowUsingTempArray(new int[] {12,-1,-7,8,-15,30,16,28},3);
        // System.out.println("print : "+ Arrays.toString(tempArr));
    }
}
