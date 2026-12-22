package DSA_Array_OneDimensioanl_practice_java.Array_manipulation_problem;

public class reverse_array {

    static void reverse_Array(int [] arr) {
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while (i <= j) {
            // step 1 -> swaping
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            // step 2 -> increment of i
            i++;

            // step 3 -> decrement of j
            j--;
        }


        // step 4 -> array has been reversed 
        for (int k : arr) {
        System.out.println(k);
        }
    }

    public static void main(String[] args) {
        
        // ===============================================================
        // reverse a array
        // ===============================================================

        System.out.println("reverse an array ....");

        int arr[] = {1 , 2 , 3 , 4 , 5};
        reverse_Array(arr);

    }
}