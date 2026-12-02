import java.util.Scanner;

public class sample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // question 3 -> print the perfect tringle pattern
        System.out.println("print the perfect tringle pattern ");

        System.out.println("enter any number for printing tringle : ");
        int x = sc.nextInt();

        for (int row = 1 ; row <= x ; row++) {
            for (int col = 1 ; col <= row ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("tringle printed successfully...");

        // question 2-> print the perfect square pattern
        System.out.println("print the perfect square pattern");
        
        System.out.println("enter any number for printing square : ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int row = 1 ; row <= n ; row++) {
            for (int col = 1 ; col <= n ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("code execution successfully....");


        // quesition 1-> take name , age , education qualification as input from user and print their information

        System.out.println("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your education qualification : ");
        String edu_qula = sc.nextLine();

        System.out.println("student information are : ");

        System.out.println("name of the student : " + name);
        System.out.println("age of the student : " + age);
        System.out.println("education qualification of the student : " + edu_qula);

        System.out.println("code execution successfully....");

    }
}