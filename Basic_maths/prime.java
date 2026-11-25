package Basic_maths;

public class prime {

    static boolean Is_prime(int value){ // this method belong to problem (7)
        for(int i = 2 ; i*i <= value ; i++){
            if(value % i == 0){
                System.out.println("not a prime number");
                return false;
            }
        }
        System.out.println("it is a prime number");
        return true;
    }

    public static void main(String[] args) {
        
        // problem -> check the given number is prime or not
        System.out.println(" given number is prime or not");
        //int hi = 17;
        System.out.println("ans is : " + Is_prime(10));
    }

}