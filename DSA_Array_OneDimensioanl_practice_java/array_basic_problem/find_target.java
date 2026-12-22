package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class find_target {

    static boolean getTarget(int [] arr , int target) {
        int size = arr.length;

        for (int i = 0 ; i < size ; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
              
        // ===============================================================
        // search for the element in an array (linear search)
        // ===============================================================

        System.out.println("find the target in the given array ...");

        int [] arr = {1 ,3 , 6 , 8 , 9};
        boolean ans = getTarget(arr, 33);

        System.out.println("target found : " + ans);

    }
}