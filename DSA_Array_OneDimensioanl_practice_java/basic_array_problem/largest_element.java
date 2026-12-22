package DSA_Array_OneDimensioanl_practice_java.basic_array_problem;

public class largest_element {
    public static void main(String[] args) {
        
        // find the largest element in the given array

        int arr[] = {4 , 6 , 43 , 90 , 87 , 44 , 33 , 40 , 99};

        int n = arr.length;
        int max = arr[0];

        for (int i = 0 ; i < n ; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("maximum element of the array : " + max);
        System.out.println("---------------------");

    }
}