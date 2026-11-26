package loops_java;

public class prime_number {
    public static void main(String[] args) {

        // question ->  print all the prime numbers between 1 to 100

        for(int a = 2 ; a <= 100 ; a++) {
            boolean isPrime = true;

            for (int b = 2 ; b < a ; b++){
                if (a % b == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println("your prime number is : " + a);
            }
        }

        System.out.println("code execution complete....");

    }
}