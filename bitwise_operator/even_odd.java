package bitwise_operator;
import java.util.Scanner;

public class even_odd {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        // ===============================================================
        // check even and odd number using bitwise operator
        // ===============================================================

        // check given number is even or odd(bitwise operator)
        // and oper -> 1 & 1 => 1 (other case 0)
        
        System.out.println("enter a number : ");
        int n = sc.nextInt();

        if ((n & 1) == 0) {
            System.out.println("even number : " + n);
        } else {
            System.out.println("odd number : " + n);
        }

        System.out.println("code execution successfully....");

    }
}