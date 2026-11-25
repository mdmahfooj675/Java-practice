package Basic_maths;

public class sum_digit {
        static int  sum_digits(int n){ 
        int sum = 0;
        while (n != 0){
            int dig = n % 10; // it give the last digit
            sum += dig;
            n /= 10;  // it remove the last digit
        }
        return sum;
    }

    public static void main(String[] args) {
        
        //  problem -> print the sum of all digits present in the given number
        System.out.println("print the sum of all  digit of a given number");

        int n = 123456789;
        int sum = sum_digits(n);
        
        System.out.println("total sum of the digits : " + sum);

        System.out.println("code execution completed....");

    }
    
}