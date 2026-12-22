package DSA_Array_OneDimensioanl_practice_java.Array_manipulation_problem;
import java.util.HashMap;

public class highest_lowest_freq {
    static int[] get_highest_lowest_frequncy(int arr[]) {

        HashMap<Integer , Integer> freq = new HashMap<>();

        // insert data
        for (int num : arr) {
            freq.put(num , freq.getOrDefault(num, 0) + 1);
        }

        // for getting the highest value or freq
        // hash map is ready
        int highest_freq = Integer.MIN_VALUE;
        int highest_num = -1;

        for (int key : freq.keySet()) {
            int current_key = key;
            int current_freq = freq.get(key);

            if (current_freq > highest_freq) {
                // update the highest
                highest_freq = current_freq;
                highest_num = current_key;
            }
        }

        // for getting the lowest value or freq
        int lowest_freq = Integer.MAX_VALUE;
        int lowest_num = -1;

        for (int key : freq.keySet()) {
            int current_key = key;
            int current_freq = freq.get(key);

            if (current_freq < lowest_freq) {
                // update
                lowest_freq = current_freq;
                lowest_num = current_key;
            }

        }

        int ans[] = {highest_freq , lowest_freq};
        return ans;

    }

    public static void main(String[] args) {
        
        // ===============================================================
        // identify element with highest and lowest frequncy
        // ===============================================================

        System.out.println("identify element with highest and lowest frequncy ....");
 
        int arr[] = {1 , 2 , 2 , 3 , 3 , 3 , 4 , 4 , 5 , 5 , 5 , 5 , 5};
        int ans[] = get_highest_lowest_frequncy(arr);

        System.out.println("highest frequncy number : " + ans[0]);
        System.out.println("lowest frequncy number : " + ans[1]);
    }
}