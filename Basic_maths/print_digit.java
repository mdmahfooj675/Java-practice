package Basic_maths;

public class print_digit {

    static void print_digits(int num){  
        while (num != 0){
            int digit = num % 10;
            System.out.println("digits : " + digit);
            num /= 10;
        }
    }


    public static void main(String[] args) {

    // problem -> print the all digits present in the given number
        System.out.println("Print the all digits present in the given number");
        int num = 51387;
        print_digits(num);

        System.out.println("code execution successfully.....");
}

}