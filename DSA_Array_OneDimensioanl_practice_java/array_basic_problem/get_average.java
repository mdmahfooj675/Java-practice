package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class get_average {

    static double getAverage(int [] arr) {

        // initially sum is zero
        double sum = 0;

        // loop get the sum of all the elements present in array
        for (int i : arr) {
        sum += i;
        }

        // it calculate the length of the array
        int size = arr.length;

        // it calculate tha average of the array
        double avg = sum / size;
        return avg;
    }
  
    public static void main(String[] args) {
        
        // ===============================================================
        // find the average of the array elements
        // ===============================================================

        System.out.println("finding the average of the array elements....");

        int [] arr = {2 , 3, 4 ,1};
        System.out.println("average of the array : " + getAverage(arr));

    }
}