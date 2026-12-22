package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class unsorted_element {

    static int getSortedElement (int arr[]) {

        // if arr[i+1] > arr[i] -> ok move forwad
        // if break sout arr[i+1]

        for (int i = 0 ; i < arr.length ; i++) {
            if (arr[i+1] <= arr[i]) {
                return arr[i+1];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        
        // ===============================================================
        // find the first unsorted element of array
        // ===============================================================

        System.out.println("first unsorted element of array....");

        int arr[] = {1 , 2 , 3 , 5 , 4};
        int ans = getSortedElement(arr);

        System.out.println("first unsorted element : " + ans);
    }
}