package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class remove_dublicate_sortedArray {

    public int removeDublicate (int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 1;

        while (j < n) {

            if(nums[i] == nums[j]) {
                // unique element match
                j++;
            }

            else {
                // no unique element match
                i++;
                nums[i] = nums[j];
                j++;
            }
        }

        return i+1;
    }
    public static void main(String[] args) {
        
        // ==============================================================================================================
        // Remove dublicates values from sorted array...
        // ==============================================================================================================

        int[] nums = {1 , 2 , 2 , 2 , 3 , 3 , 4 , 4 , 5 , 6 , 6};

        remove_dublicate_sortedArray obj = new remove_dublicate_sortedArray();
        int result = obj.removeDublicate(nums);

        System.out.println("total unique element : " + result);
 
    }
}