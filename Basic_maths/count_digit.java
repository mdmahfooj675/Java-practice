package Basic_maths;
public class count_digit {

    static int  count_digits(int Num){ 
        int count = 0;
        while (Num != 0){
            int dig = Num % 10; // it give the last digit of number
            count++;
            Num /= 10; // it remove the last digit
        }
        return count;
    }
public static void main(String[] args) {
    
        // problem -> count the all digits present in the given number
        System.out.println("count the digit of a given number");
        int Num = 5654;
        int ans = count_digits(Num);
        System.out.println("total digits in the number : " + ans);

        System.out.println("code execution successfully....");
}

}