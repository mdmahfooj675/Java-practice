package Basic_maths;

public class is_perfect_number {

    static boolean is_perfect_number (int nuum){ 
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

    public static void main(String[] args) {
        
        // problem -> check weather given number is perfect number or not
        System.out.println("check the given number is prefect  number or not ");
        System.out.println("ans : " + is_perfect_number(6));
    }
}
