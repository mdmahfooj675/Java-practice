package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class multiply_arr {
    
    static int[] multiplyBy10 (int [] arr) {
        int size = arr.length;
        int new_arr[] = new int[size]; 

        for (int i = 0 ; i < size ; i++) {
            int element = arr[i];
            int new_element = element * 10;
            new_arr[i] = new_element;
        }
        return new_arr;
    }

    public static void main(String[] args) {
        
        // ===============================================================
        // multiply each element of array by 10
        // ===============================================================

        System.out.println("multiply each element of array by 10....");

        int [] arr = {2 , 3 , 5 , 9 , 12};
        int ans_arr [] = multiplyBy10(arr);

        for (int i : ans_arr) {
            System.out.println(i);
        }

    }
}