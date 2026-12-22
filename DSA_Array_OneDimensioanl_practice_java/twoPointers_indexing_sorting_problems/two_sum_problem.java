package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class two_sum_problem {

    public int[] twoSum(int [] nums , int target) {
        int n = nums.length;

        for (int i = 0 ; i < n ; i++) {
            for (int j = i+1 ; j < n ; j++) {
                if (nums[i] + nums[j] == target){
                    int [] ans = {nums[i] , nums[j]};
                    return ans;
                }
            }
        }

        int[] ans = {};
        return ans;
    } 


    public static void main(String[] args) {

        // ==============================================================================================================
        // two sum problem (printing the values)
        // ==============================================================================================================


        // in a given array find the pair of element that equal to the array 
        // print the pair of values

        int[] nums = {3, 5, 8, 6, 9, 4, 1};
        int target = 10;

        two_sum_problem obj = new two_sum_problem();
        int[] result = obj.twoSum(nums, target);

        if (result.length == 0) {
            System.out.println("No pair found");
        } else {
            System.out.println("Pair elements : " + result[0] + ", " + result[1]);
        }
    }
}