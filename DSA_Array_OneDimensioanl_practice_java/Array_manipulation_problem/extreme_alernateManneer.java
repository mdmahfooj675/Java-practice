package DSA_Array_OneDimensioanl_practice_java.Array_manipulation_problem;

public class extreme_alernateManneer {

    static void AternateManner (int arr[]) {
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while (i <= j) {
            if (i == j) {
                System.out.println(arr[i]);
                return;
            } else {
                System.out.println(arr[i]);
                i++;

                System.out.println(arr[j]);
                j--;
            }
        }
    }

    public static void main(String[] args) {
        
        // ===============================================================
        // print extreme elements in an alternate array
        // ===============================================================

        System.out.println("print extreme elements in an alternate array....");

        int arr[] = {1 , 2 , 3 , 4 , 5};
        AternateManner(arr);
        
    }
}