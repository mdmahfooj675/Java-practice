import java.util.Scanner;

public class basic_maths {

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

    static void all_prime(int y) {
        for (int value = 2; value <= y; value++) {
            boolean is_prime = Is_prime(value);

            if (is_prime) {
                System.out.println("Prime number: " + value);
            }
        }
    }

    static boolean is_perfect_number (int nuum){ // this method belong to problem (11)
        int sum = 1;
        for(int i = 2 ; i*i <= nuum ; i++){
            if(nuum % i == 0){
                int first_factor = i;
                int second_factor = nuum/i;
                sum = sum + first_factor + second_factor;
            }
        }
        if (sum == nuum){
            return true;
        } else {
            return false;
        }
    }

    static boolean is_armstrong_number(int num ){ // this method belongs to the problem (10)
        int sum = 0;
        int original_num = num;

        while(num != 0){
            int digit = num % 10;
            int cube_digit = digit * digit * digit;
            sum += cube_digit;
            num /= 10;
        }
        if(sum == original_num){
            System.out.println("it is an armstrong number");
            return true;
        } else {
            System.out.println("it is not an armstrong number");
            return false;
        }
    }

    static int get_gcd(int m , int n){   // this method belongs to the problem (8)
        while (n != 0){
            int old_value_of_n = n;
            n = m % n;
            m = old_value_of_n;
        }
        int solution = m;
        return solution;
    }

    static int get_lcm(int m , int n){  // this method belongs to the problem (9)
        int gcd = get_gcd(m , n);
        int product = m * n;
        int lcm = product/gcd;

        return lcm;
    }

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

    static boolean is_prime(int num){ // this method belongs to the problem (6)
        for(int i = 2 ; i <= num-1 ; i++){
            if (num % i == 0){
                System.out.println("not a prime number");
                return false;
            }
        }
        System.out.println("it is a prime number");
        return true;
    }

    static boolean is_palindrome(int num){ // this function belongs to the problem (5)
        int original_num = num;
        int reverse_num = 0;
        while(num != 0){
            int digit = num % 10;
            reverse_num = reverse_num*10 + digit;
            num /= 10;
        }
        if(original_num == reverse_num){
            System.out.println("it is a palindrome number ");
            return true;
        } else {
            System.out.println("it is not a palindrome number ");
            return false;
        }
        //return original_num == reverse_num;
    }

    static int reverse_number(int x){  // this function belongs to the problem (4)
        int revNum = 0;
        while (x != 0){
            int digit = x % 10;  // it gives last digit
            revNum = revNum*10 + digit;
            x /= 10; // it remove the last digit
        }
        return revNum;
    }

    static int  sum_digits(int n){ //  this function belongs to the problem (3)
        int sum = 0;
        while (n != 0){
            int dig = n % 10; // it give the last digit
            sum += dig;
            n /= 10;  // it remove the last digit
        }
        return sum;
    }

    static int  count_digits(int Num){ //  this function belongs to the problem (2)
        int count = 0;
        while (Num != 0){
            int dig = Num % 10; // it give the last digit of number
            count++;
            Num /= 10; // it remove the last digit
        }
        return count;
    }

    static void print_digits(int num){  // this function belongs to the problem (1)
        while (num != 0){
            int digit = num % 10;
            System.out.println("digits : " + digit);
            num /= 10;
        }
    }

    public static void main(String[] args) {

        // problem 12.print all the prime numbers between 1 to n
        System.out.println(" 12. print all the prime numbers between 1 to n");
        //int hi = 17;
        all_prime(10);

        System.out.println("===================================");

        // problem 11. check weather given number is perfect number or not
        System.out.println("11. check the given number is prefect  number or not ");
        System.out.println("ans : " + is_perfect_number(6));

        System.out.println("===================================");

        // problem 10. check weather given number is armstrong number or not
        System.out.println("10. check the given number is armstrong number or not ");
        System.out.println("ans : " + is_armstrong_number(153));

        System.out.println("===================================");

        // problem 9. find the lcm (lowest common factor of the given number)
        System.out.println("9. find the lcm of a given  number");
        System.out.println("lcm : " + get_lcm(18 , 12));

        System.out.println("===================================");

        // problem 8. find the greatest common division (GCD) of the number
        System.out.println("8. find the gcd of a given number");
        System.out.println("gcd of the number : " + get_gcd(18,12));

        System.out.println("===================================");

        // problem 7. check the given number is prime or not
        System.out.println(" 7. given number is prime or not");
        //int hi = 17;
        System.out.println("ans is : " + Is_prime(10));

        System.out.println("===================================");

        // problem 6. check the given number is prime or not
        System.out.println(" 6. given number is prime or not");
        int pme = 17;
        System.out.println(is_prime(pme));

        System.out.println("===================================");

        // problem 5. chack weather the given number is palindrome or not
        System.out.println(" 5. check the given number is palindrome or not");
        boolean palin = is_palindrome(1234);
        System.out.println(palin);

        System.out.println("===================================");

        // problem 4. reverse the given number
        System.out.println(" 4. print the reverse of the given number");
        int x = 12345;
        int rev_num = reverse_number(x);
        System.out.println("reverse number is : " + rev_num);

        System.out.println("===================================");

        // problem 3. print the sum of all digits present in the given number
        System.out.println("3. print the sum of all  digit of a given number");
        int n = 123456789;
        int sum = sum_digits(n);
        System.out.println("total sum of the digits : " + sum);

        System.out.println("===================================");

        // problem 2. count the all digits present in the given number
        System.out.println("2. count the digit of a given number");
        int Num = 5654;
        int ans = count_digits(Num);
        System.out.println("total digits in the number : " + ans);
        System.out.println("===================================");

        // problem 1. print the all digits present in the given number
        System.out.println("1. Print the all digits present in the given number");
        int num = 51387;
        print_digits(num);
    }
}