package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class get_maximum {

    static int getMaximum(int [] arr) {
        
        // suppose the first element is the max element of the array
        int max = arr[0];

        // compare all element of the max
        // if max < max[i] -> max update
        for (int i = 0 ; i < arr.length ; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }


    public static void main(String[] args) {
                
        // ===============================================================
        // find the maximum elements of the array 
        // ===============================================================

        System.out.println("find the maximum elements of the array ....");

        int arr[] = {5 , 7 , 9 , 4 , 8};
        int ans = getMaximum(arr);

        System.out.println("maximum element of arr : " + ans);
    }
}