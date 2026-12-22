package DSA_Array_OneDimensioanl_practice_java.Array_manipulation_problem;
import java.util.HashMap;

public class mode_array {

    static int getMode (int arr[]) {

        HashMap<Integer , Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num , freq.getOrDefault(num, 0) + 1);
        }

        // for (int i : freq.keySet()) {
        //     // i -> represent ket
        //     System.out.println(i + " -> " + freq.get(i));
        // }

        int max_freq = -1;
        int max_freq_key = -1;

        for (int key : freq.keySet()) {
            int current_key = key;
            int current_key_freq = freq.get(key);

            if (current_key_freq > max_freq) {
                // obtain new max
                max_freq = current_key_freq;
                max_freq_key = current_key;
            }
        }
        // after loop ending max frequency key is ready
        return max_freq_key;
    }

    
    public static void main(String[] args) {
        
        // ===============================================================
        // find the mode of the array
        // ===============================================================

        System.out.println("find the mode of the array ....");
 
        int arr[] = {1 , 2 , 2 , 3 , 3 , 3 , 4 , 4 , 5 , 5 , 5 , 5 , 5};
        int ans = getMode(arr);
        System.out.println("maximum frequency value in array : " + ans);
    }
}