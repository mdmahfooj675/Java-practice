package DSA_Array_OneDimensioanl_practice_java.basic_array_problem;

public class missing_element {

    public static int missingNumber(int[] nums) {
        int xor_Sum = 0;

        // xor with all the array element
        for(int n : nums) {
            xor_Sum = xor_Sum ^ n;
        }

        // xor with the element in the range
        int n = nums.length;

        for (int i = 0 ; i <= n ; i++) {
            xor_Sum = xor_Sum ^ i;
        }

        return xor_Sum;
    }
   
    public static void main(String[] args) {
        
        int[] nums = {3, 0, 1 , 4 , 2 , 6};
        int result = missingNumber(nums);

        System.out.println("Missing Number: " + result);
    }
}