package loops_java;

public class break_keyword {
    public static void main(String[] args) {

        // break keyword uning loop
        for(int y = 1 ; y <= 10 ; y++){
            if(y == 5){
                break;
            }
            System.out.println("value of i : " + y);
        }

        System.out.println("code execution completed.....");

    }
}
