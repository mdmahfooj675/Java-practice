package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class three_sum_problem {

    public int[] threeSum(int [] nums , int target) {
        int n = nums.length;

        for (int i = 0 ; i < n ; i++) {
            for (int j = i+1 ; j < n ; j++) {
                for (int k = i+2 ; k < n ; k++) {
                    if (nums[i] + nums[j] + nums[k] == target) {
                        int[] ans = {nums[i] , nums[j] , nums[k]};
                        return ans;
                    }
                }
            }
        }

        int[] ans = {};
        return ans;
    }
    public static void main(String[] args) {
        
        // ==============================================================================================================
        // three sum problem (printing the values)
        // ==============================================================================================================


        // in a given array find the triplet of element that equal to the array 
        // print the triplet of values

        int[] nums = {3 , 5 , 7 , 2 , 1 , 0 , 9 , 8};
        int target = 15;

        three_sum_problem obj = new three_sum_problem();
        int[] result = obj.threeSum(nums , target);


        if (result.length == 0) {
            System.out.println("No triplet found");
        } else {
            System.out.println("index of triplet elements : " 
                + result[0] + ", " + result[1] + ", " + result[2]);
        }
    }
}