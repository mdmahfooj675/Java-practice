package bitwise_operator;

public class last_set_bit {
    public static void main(String[] args) {

        int n = 12;

        int lastBit = n & (-n);   // keeps only the lowest set bit

        System.out.println("Number: " + n + " (binary " + Integer.toBinaryString(n) + ")");
        System.out.println("Last set bit value: " + lastBit);
        System.out.println("Binary of last set bit: " + Integer.toBinaryString(lastBit));
    
          System.out.println("---------------------");
        
        int x = 10;
        System.out.println((x & -(x)));

    }
}