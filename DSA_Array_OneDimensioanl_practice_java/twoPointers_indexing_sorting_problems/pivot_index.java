package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class pivot_index {

    public int pivotIndex (int [] nums) {
        int n = nums.length;
        int leftSum[] = new int[n];
        int rightSum[] = new int[n];

        // fill the left sum array
        leftSum[0] = nums[0];
        
        for (int i = 1 ; i < n ; i++) {
            leftSum[i] = leftSum[i-1] + nums[i];
        }

        // fill the right sum array
        rightSum[n-1] = nums[n-1];

        for (int i = n-2 ; i >= 0 ; i--) {
            rightSum[i] = rightSum[i+1] + nums[i];
        }

        // check the equality index
        for (int i = 0 ; i < n ; i++) {
            if(leftSum[i] == rightSum[i]) {
                return i;
            }
        } 

        return -1;
    }
    public static void main(String[] args) {
        
        // ==============================================================================================================
        // pivot index
        // the mid index where the sum of all left element is equal to the right element
        // ==============================================================================================================

        int[] nums = {1 , 7 , 3 , 6 , 5 , 6};

        pivot_index obj = new pivot_index();
        int result = obj.pivotIndex(nums);

        System.out.println("pivot index : " + result);
    }
}