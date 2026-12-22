package DSA_Array_OneDimensioanl_practice_java.basic_array_problem;

public class unique_element {

    public static int uniqueElement(int [] nums) {

        int xorsum = 0;

        for (int n : nums) {
            xorsum = xorsum ^ n;
        }

        return xorsum;
    }
    public static void main(String[] args) {
        int[] nums = {1  , 4 , 3 , 2 , 1 , 4 , 2};

        int result = uniqueElement(nums);
        System.out.println("missing number : " + result);
    }
}