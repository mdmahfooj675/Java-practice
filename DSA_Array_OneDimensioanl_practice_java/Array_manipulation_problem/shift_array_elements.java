package DSA_Array_OneDimensioanl_practice_java.Array_manipulation_problem;

public class shift_array_elements {

        static void shiftBy1(int[] arr) {

            //step 1 -> store the value of last element in temp idx
            int n = arr.length;
            int temp = arr[n-1];

            //step 2 -> shift all the values of the array
            for (int i = n-1 ; i > 0 ; i--) {
                arr[i] = arr[i-1];
            }

            //step 3 -> copy the temp value to the idx 0
            arr[0] = temp;

        }

    public static void main(String[] args) {
        
        // ===============================================================
        // shift array elements in one positions
        // ===============================================================

        System.out.println("shift array elements in one positions ....");

        int [] arr = {1 , 2 , 3 , 4 ,5};
        shiftBy1(arr);

        for(int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();
    }
}