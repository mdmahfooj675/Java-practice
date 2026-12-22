package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class positive_negative_sum {

    static int[] getPosNegSum (int arr[]) {
        int positive_sum = 0;
        int negative_sum = 0;

        for (int i = 0 ; i < arr.length ; i++) {
            if (arr[i] > 0) {
                // number is +ve
                positive_sum = positive_sum + arr[i];
            }
            else {
                // number is -ve
                negative_sum = negative_sum + arr[i];
            }
        }
        int ans[] = {positive_sum , negative_sum};
        return ans;
    }
    public static void main(String[] args) {
        
        // ===============================================================
        // return the sum of +ve and -ve numbers 
        // ===============================================================

        System.out.println("return the sum of +ve and -ve numbers....");

        int [] arr = {3 , 4 , -7 , 5 , -3 , 2 , -4 , 1};
        int ans[] = getPosNegSum(arr);

        System.out.println("positive sum of array : " + ans[0]);
        System.out.println("negative sum of array : " + ans[1]);
    }
}