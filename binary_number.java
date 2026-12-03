import java.util.Scanner;

public class binary_number {   // the class name must match the file name, Main.java
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("binary of the number : 0");
            return;
        }

        long ans = 0;    // long so larger binary numbers don't overflow
        long place = 1;  // place value of the current bit: 1, 10, 100, ...

        while (n > 0) {
            int bit = n & 1;          // last bit (0 or 1)
            ans = ans + bit * place;  // add it at the right position
            place = place * 10;       // move to the next position
            n = n >> 1;               // shift right and SAVE the result
        }

        System.out.println("binary of the number : " + ans);
    }
}