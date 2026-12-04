package bitwise_operator;

public class unique_element {
    public static void main(String[] args) {
    
        int[] arr = {4, 1, 2, 1, 2};   // declare and fill an array

        int reuslt = 0;                  // starting value before the loop

        for (int x : arr) {             // visit each element one by one
             reuslt ^= x;          // update the variable on every pass
        }       

        System.out.println("unique element : " + reuslt);      // print the result
    }
}