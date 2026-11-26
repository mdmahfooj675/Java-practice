package loops_java;

public class nested_while_loop {
    public static void main(String[] args) {
        
        // simple code of nested while loop

        int r = 1;
        while(r <= 2){
            int q = 1;
            while(q <= 3){
                System.out.println("r = " + r + ", q = " + q);
                q++;
            }
            r++;
        }

        System.out.println("code execution completed....");
    }
    
}