package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

import java.util.ArrayList;
import java.util.List;

public class missingElement_withDublicates {

    public List<Integer> find_disappear_number (int[] nums) {

        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        // marking the values
        for (int index = 0 ; index < n ; index++) {
            int value = Math.abs(nums[index]);
            int position = value - 1;

            // mark that the position
            if (nums[position] > 0) {
                nums[position] = -nums[position];
            }
        }

        // travel the array
        // whenever you encounter a +ve value , print the number at the same time

        for (int i = 0 ; i < n ; i++) {
            if (nums[i] > 0) {
                int value_At_this_index = i+1;
                ans.add(value_At_this_index);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        
        // ==============================================================================================================
        // missing element from an array with dublicates
        // the number which not present in the array based on the range
        // ==============================================================================================================

        int[] nums = {1 , 4 , 4 , 5 , 2 , 2};

        missingElement_withDublicates obj = new missingElement_withDublicates();
        List<Integer> result = obj.find_disappear_number(nums);

        System.out.println("missing element form the range : " + result);

    }
}