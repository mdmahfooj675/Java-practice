package DSA_Array_OneDimensioanl_practice_java;

public class Kadanes_Algo_MaximumSubArray {

    public int maxSubArray (int [] nums) {
        int sum = 0;
        int max_Sum = Integer.MIN_VALUE;

        for (int i = 0 ; i < nums.length ; i++) {
            
            // step 1-> create the sum
            sum = sum + nums[i];

            // step 2-> update the max_sum
            max_Sum = Math.max(max_Sum , sum);

            // step 3-> sum check for -ve values
            if (sum < 0) {
                sum = 0;
            }

        }

        return max_Sum;
    }

    public static void main(String[] args) {
        
        // ==============================================================================================================
        // maximum sum contigious sub array (kadanes algorithum)
        // ==============================================================================================================

       // int [] nums = {-2 , 1 , -3 , 4 , -1 , 2 , 1 , -5 , 4};
        int [] nums =  {5 , 4 , -1 , 7 , 8};

        Kadanes_Algo_MaximumSubArray obj = new Kadanes_Algo_MaximumSubArray();
        int ans = obj.maxSubArray(nums);

        System.out.println("maximum sum of contigous subarray : " + ans);

    }
}