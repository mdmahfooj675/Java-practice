package loops_java;

import java.util.Scanner;

public class sum_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // print the sum of all the numbers between 1 to n

        System.out.println("Enter a number : ");
        int Value = sc.nextInt();

        int sum = 0;
        for(int d = 1 ; d <= Value ; d++) {
            System.out.println("your numbers are : " + d);
            sum = sum + d;
        }

        System.out.println("sum of the numbers : " + sum);

        System.out.println("code completed..");
    }
}