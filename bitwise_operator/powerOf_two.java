package bitwise_operator;
import java.util.Scanner;

public class powerOf_two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // ===============================================================
        // power of two using bitwise operator
        // ===============================================================

        // solving with using basic concept
        // =====================

        // if set bit -> 1 -> power of two
        // if set bit -> not 1 -> not power of two

        System.out.println("enter a number : ");
        int n = sc.nextInt();

        int count = 0;

        while (n != 0) {
            if ((n & 1) != 0) {
                // got a set bit
                count++;
            }
            
            // right shift to remove this bit
            n = n >> 1;
        }

        System.out.println("total set bit : " + count);
        System.out.println("---------------------");


        // ===============================================================

        // solving this problem with faster way -> (n & (n - 1))
        // n and (n-1) -> give 0 

        System.out.println("enter a number : ");
        int x = sc.nextInt();

        if ((n & (n - 1)) == 0) {
            System.out.println("power of two number : " + x);
        } else {
            System.out.println("not power of two : " + x);
        }

    }
}
