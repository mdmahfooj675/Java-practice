package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class three_sum_problem3 {

    public List<List<Integer>> three_sum_problem3 (int[] arr) {
        int n = arr.length;
        int target = 0;

        Set<List<Integer>> output = new HashSet<>();

        for (int i = 0 ; i < n-2 ; i++) {
            for (int j = i+1 ; j < n-1 ; j++) {
                for (int k = j+1 ; k < n ; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {

                        List<Integer> temp = new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);

                        Collections.sort(temp);
                        output.add(temp);
                        
                    }
                }
            }
        }
        return new ArrayList<>(output);
    }
    public static void main(String[] args) {
        
        // ==============================================================================================================
        // three sum problem (printing the values)
        // leetcode question 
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