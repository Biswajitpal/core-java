import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {
    public int[] twoSumInSortedArray(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            int sum = nums[left] + nums[right];
            if(sum == target){
                return new int[]{left, right};
            }else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        return new int[]{-1, -1}; // Return -1 if no solution found
    }
    public int[] twoSum(int[] arr, int target){
        Map<Integer, Integer> map = new HashMap<>();
        int i = 0; int j= arr.length;
        while(i<j){
            if(map.containsKey(arr[i])){
                if(map.get(arr[i]) == target -arr[i]){
                    System.out.println((target - arr[i]) + "-->" + arr[i]);
                    return new int[] {(target - arr[i]), arr[i]};
                }
            }else{
                map.put(target-arr[i], arr[i]);
            }
            i++;
        }
        return new int[] {-1,-1};
    }

    public static void main(String[] args) {
        TwoSumProblem tsp = new TwoSumProblem();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        // int[] result = tsp.twoSumInSortedArray(nums, target);
        int[] result = tsp.twoSum(nums, target);
        System.out.println("Indices1: " + result[0] + ", " + result[1]);
    }
}
