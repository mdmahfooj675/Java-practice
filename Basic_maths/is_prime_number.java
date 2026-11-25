package Basic_maths;

public class is_prime_number {
    
    static boolean Is_prime_number(int value) {
        if (value < 2) {
            return false;
        }

        for (int i = 2; i * i <= value; i++) {
            if (value % i == 0) {
                return false;
            }
        }

        return true;
    }


    static boolean Is_prime(int value){ 
        for(int i = 2 ; i*i <= value ; i++){
            if(value % i == 0){
                System.out.println("not a prime number");
                return false;
            }
        }
        System.out.println("it is a prime number");
        return true;
    }


    static void all_prime(int y) {
        for (int value = 2; value <= y; value++) {
            boolean is_prime = Is_prime(value);

            if (is_prime) {
                System.out.println("Prime number: " + value);
            }
        }
    }

    public static void main(String[] args) {

        // problem -> print all the prime numbers between 1 to n
        System.out.println(" print all the prime numbers between 1 to n");
        //int hi = 17;
        all_prime(10);

    }
}
