package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class two_sum_problem2 {

    public int[] TwoSum(int[] arr , int target) {
        int n = arr.length;

        for (int i = 0 ; i < n ; i++) {
            for (int j = i+1 ; j < n ; j++) {
                if (arr[i] + arr[j] == target) {
                    int [] ans = {i , j};
                    return ans;
                }
            }
        }
        int [] ans = {};
        return ans;
    }
    public static void main(String[] args) {

        // ==============================================================================================================
        // two sum problem (printing the indexes)
        // ==============================================================================================================


        // in a given array find the pair of element that equal to the array 
        // print the index of the pair values
        
        int[] arr = {3 , 5 , 2 , 6 , 8 , 9 , 0};
        int target = 10;

        two_sum_problem2 obj = new two_sum_problem2();
        int[] result = obj.TwoSum(arr, target);

         if (result.length == 0) {
            System.out.println("No pair found");
        } else {
            System.out.println("index of pair elements : " + result[0] + ", " + result[1]);
        }

    }
}