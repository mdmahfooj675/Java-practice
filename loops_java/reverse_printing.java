package loops_java;
import java.util.Scanner;

public class reverse_printing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // question -> take input a number form user and print the numbers from n  to 1

        System.out.println("Enter a number : " );
        int Num = sc.nextInt();

        for (int i = Num ; i >= 1 ; i--) {
             System.out.println("numbers is : " + i);
        }

    }
}