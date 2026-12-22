package DSA_Array_OneDimensioanl_practice_java.twoPointers_indexing_sorting_problems;

import java.util.HashMap;

public class first_repeting_element {

    public int First_Repeting_Element (int[] arr) {
        HashMap<Integer , Integer> freq = new HashMap<>();

        // store the frequncy
        for (int num : arr) {
            freq.put(num , freq.getOrDefault(num, 0) + 1);
        }

        for (int i : arr) {
            if(freq.get(i) > 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        
        // ==============================================================================================================
        // find the first repeting element of  array...
        // ==============================================================================================================

        int[] arr = {1 , 3 , 5 , 3 , 6 , 9};

        first_repeting_element obj = new first_repeting_element();
        int result = obj.First_Repeting_Element(arr);

        System.out.println("first repeting element : " + result);

    }
}