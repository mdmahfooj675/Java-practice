package bitwise_operator;

public class operator_type {
    public static void main(String[] args) {
        
        // ===============================================================
        // how to use bitwise operator in java
        // ===============================================================

        int a = 5; // in binary representation of 5 -> 00000101 
        int b = 6; // in binary representation of 6 -> 00000110

        // bitwise AND (&) operator
        System.out.println("using bitwuse AND(&) operator : " + (a & b));
        System.out.println("---------------------");

        // bitwuse OR(|) operator
        System.out.println("using bitwuse OR(|) operator : " + (a | b));
        System.out.println("---------------------");

        // bitwuse XOR(^) operator
        System.out.println("using bitwuse XOR(^) operator : " + (a ^ b));
        System.out.println("---------------------");

        // bitwuse NOT(~) operator
        System.out.println("using bitwuse NOT(~) operator : " + (~a));
        System.out.println("---------------------");

        // bitwuse NOT(~) operator
        System.out.println("using bitwuse NOT(~) operator : " + (~b));
        System.out.println("---------------------");


        // left shift (<<) bitwise operator
        int n = 1;
        for (int i = 1 ; i <= 32 ; i++) {
            n = n << 1;
            System.out.println("bitwise left shift : " + (n));
            System.out.println();
        }
        System.out.println("---------------------");
        
        // right shift (>>) bitwise operator
        int x = 100;
        for (int i = 1 ; i <= 10 ; i++) {
            x = x >> 1;
            System.out.println("bitwise right shift : " + (x));
            System.out.println();
        }
        System.out.println("---------------------");

    }
}