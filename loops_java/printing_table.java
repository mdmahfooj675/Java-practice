package loops_java;
import java.util.Scanner;

public class printing_table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // question -> print the 10 multiplies of n

        System.out.println("Enter the value of n : ");
        int value = sc.nextInt();

        for (int r = 1 ; r <= 10 ; r++){
            System.out.println("multiplies of n : " + (value * r));
        }

        System.out.println("code execution completed....");

    }
}