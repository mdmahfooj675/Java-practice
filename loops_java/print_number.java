package loops_java;
import java.util.Scanner;

public class print_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        // take the numbers input from user and print it 

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        for (int i = 1 ; i <= n ; i++){
            System.out.println("value of i is : " + i);
        }

        System.out.println("code execution sucessfully...");

    }
}