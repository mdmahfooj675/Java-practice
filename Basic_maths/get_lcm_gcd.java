package Basic_maths;

public class get_lcm_gcd {

    static int get_gcd(int m , int n) {  
        while (n != 0){
            int old_value_of_n = n;
            n = m % n;
            m = old_value_of_n;
        }
        int solution = m;
        return solution;
    }

    static int get_lcm(int m , int n){  
        int gcd = get_gcd(m , n);
        int product = m * n;
        int lcm = product/gcd;

        return lcm;
    }

    public static void main(String[] args) {

        // problem -> find the lcm (lowest common factor of the given number)
        System.out.println("find the lcm of a given  number");
        System.out.println("lcm : " + get_lcm(18 , 12));
        
        System.out.println("------------------------");

        // problem ->  find the greatest common division (GCD) of the number
        System.out.println("find the gcd of a given number");
        System.out.println("gcd of the number : " + get_gcd(18,12));
    }
}
