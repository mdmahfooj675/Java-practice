package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

public class three_Sum_problem2 {

    public int[] ThreeSum (int[] arr , int target) {
        int n = arr.length;

        for (int i = 0 ; i < n ; i++) {
            for (int j = i+1 ; j < n ; j++) {
                for (int k = i+2 ; k < n ; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        int[] ans = {i , j , k};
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

        int[] arr = {4 , 3 , 2 , 6 , 7 ,  8 , 1 , 0};
        int target = 16;

        three_Sum_problem2 obj = new three_Sum_problem2();
        int[] result = obj.ThreeSum(arr, target);

        if (result.length == 0) {
            System.out.println("No pair found...");
        } else {
             System.out.println("index of triplet elements : " + result[0] + ", " + result[1] + ", " + result[2]);
        }

    }
}