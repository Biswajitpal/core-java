/*
No.	Problem	Difficulty
1	Sort 0s and 1s	Easy
2	Sort 0s, 1s and 2s	Medium
3	Move zeros to the left	Easy
4	Move zeros to the right	Easy
5	Separate even and odd numbers	Easy
6	Separate negative and positive numbers	Easy
7	Three-way partition around a pivot	Medium
8	Three-way QuickSort	Advanced
9	Sort an array with three arbitrary categories	Medium
10	Partition an array containing many duplicate values	Advanced
*/

public class DutchNationalFlagProblem {
    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while(mid <= high){
            if(nums[mid] == 0){
                swap(nums, low, mid);
                low++;
                mid++;
            }else if(nums[mid] == 1){
                mid++;
            }else{
                swap(nums, mid, high);
                high--;
            }
        }
    }
    public static void main(String[] args) {
        DutchNationalFlagProblem dnf = new DutchNationalFlagProblem();
        int[] nums = {2,0,2,1,1,0};
        dnf.sortColors(nums);
        for(int i : nums){
            System.out.print(i + " ");
        }
    }
}
