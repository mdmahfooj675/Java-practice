package Basic_maths;

public class is_armstrong_number {


    static boolean is_armstrong_number(int num ){ 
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
    public static void main(String[] args) {

        // problem ->  check weather given number is armstrong number or not

        System.out.println("check the given number is armstrong number or not ");
        System.out.println("ans : " + is_armstrong_number(153));

        System.out.println("code execution successfully....");
    }

}