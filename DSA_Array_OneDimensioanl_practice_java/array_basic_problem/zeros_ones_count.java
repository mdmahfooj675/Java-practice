package DSA_Array_OneDimensioanl_practice_java.array_basic_problem;

public class zeros_ones_count {

    static int[] getZreroOneCount (int arr[]) {
        int zero_count = 0;
        int ones_count = 0;

        for (int i = 0 ; i < arr.length ; i++) {
            if (arr[i] == 0) {
                zero_count ++;
            }
            else {
                ones_count += arr[i];
            }
        }
        int ans[] = {zero_count , ones_count};
        return ans;
    }

    public static void main(String[] args) {
            
        // ===============================================================
        // count the number of zeros and ones
        // ===============================================================

        System.out.println("count the number of zeros and ones....");

        int arr[] = {0 , 1 , 1 , 0 , 0 , 0 , 1 , 1};
        int ans[] = getZreroOneCount(arr);

        System.out.println("total zero count : " + ans[0]);
        System.out.println("total ones count : " + ans[1]);
    }
}