package bitwise_operator;

public class swap_number {
    public static void main(String[] args) {
        int a = 5;
        int b = 6;

        System.out.println("Before swap: a = " + a + ", b = " + b);

        a = a ^ b;   // a now holds a XOR b
        b = a ^ b;   // (a XOR b) XOR b = original a, so b gets the old a
        a = a ^ b;   // (a XOR b) XOR original a = original b, so a gets the old b

        System.out.println("After swap: a = " + a + ", b = " + b);
    }
}