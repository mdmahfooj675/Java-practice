package Basic_maths;

public class is_prime {

        static boolean is_prime(int num){ 
        for(int i = 2 ; i <= num-1 ; i++){
            if (num % i == 0){
                System.out.println("not a prime number");
                return false;
            }
        }
        System.out.println("it is a prime number");
        return true;
    }

    public static void main(String[] args) {

        //  problem -> check the given number is prime or not
        System.out.println("given number is prime or not");
        int pme = 17;
        System.out.println(is_prime(pme));
    }

}