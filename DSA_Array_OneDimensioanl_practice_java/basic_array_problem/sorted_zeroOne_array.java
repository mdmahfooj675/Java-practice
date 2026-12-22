package DSA_Array_OneDimensioanl_practice_java.basic_array_problem;

import java.util.Arrays;

public class sorted_zeroOne_array {

    public static int[] SortArray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = n-1;

        while (i < j) {
            if (nums[i] == 1 && nums[j] == 0) {
                // swaping the numbers
                nums[i] = 0;
                nums[j] = 1;

            }

            if (nums[i] == 0) {
                // increase the i
                i++;
            }

            if (nums[j] == 1) {
                // decrement of j
                j--;
            }
        }
        
        return nums;   
    }
  
    public static void main(String[] args) {
        
        int [] nums = {1 , 0 , 0 , 1 , 0 , 0 , 0 , 1 , 1};
        int[] ans = SortArray(nums);
        System.out.println(Arrays.toString(nums));
     
    }
}