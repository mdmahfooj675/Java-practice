package Basic_maths;

public class reverse_number {

   static int reverse_number(int x){  
        int revNum = 0;
        while (x != 0){
            int digit = x % 10;  // it gives last digit
            revNum = revNum*10 + digit;
            x /= 10; // it remove the last digit
        }
        return revNum;
    }


    public static void main(String[] args) {

        // problem -> reverse the given number
        System.out.println("print the reverse of the given number");
        int x = 12345;
        int rev_num = reverse_number(x);
        System.out.println("reverse number is : " + rev_num);

        System.out.println("code execution completed...");
    }

}