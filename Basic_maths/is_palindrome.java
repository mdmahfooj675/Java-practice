package Basic_maths;

public class is_palindrome {
    
    static boolean is_palindrome(int num){ 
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

    public static void main(String[] args) {

        //  problem ->chack weather the given number is palindrome or not
        System.out.println("check the given number is palindrome or not");
        boolean palin = is_palindrome(1234);
        System.out.println(palin);

        System.out.println("code execution completed..");

    }

}