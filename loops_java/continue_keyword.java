package loops_java;

public class continue_keyword {
    public static void main(String[] args) {

        // continue keyword using loop

        for(int z = 1 ; z <= 10 ; z++){
            if(z == 5){
                continue;
            }
            System.out.println("value of i : " + z);
        }

        System.out.println("code execution complete....");

    }
    
}