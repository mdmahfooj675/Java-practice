package DSA_Array_OneDimensioanl_practice_java.basic_array_problem;

public class max_min_element {
    public static void main(String[] args) {
        
        
    // find the maximum and minimum element of the givem array

        int array[] = {4 , 6 , 43 , 90 , 87 , 44 , 33 , 40 , 99};

        int len = array.length;
        int max_element = array[0];
        int min_element = array[0];

        for (int i = 0 ; i < len ; i++) {
            if (array[i] > max_element) {
                max_element = array[i];
            }

            if (array[i] < min_element) {
                min_element = array[i];
            }
        }

        System.out.println("maximum element of the array : " + max_element);
        System.out.println("minimum element of the array : " + min_element);

        System.out.println("---------------------");
        
    }
}