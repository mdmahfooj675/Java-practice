package oops_class_lecture;
  import java.io.*;

public class static_method {
        static int num = 100;
        static String str = "mahfooj";

        // this is a static method
        static void display() {
            System.out.println("static number : " + num);
            System.out.println("static string. : " + str);
        }

        // non static method
        void nonstatic() {

            // our static method can accessed in non static method
            display();
        }
        

    public static void main(String[] args) {
        
        // main 
        static_method obj = new static_method();

        // this is object to call non static method
        obj.nonstatic();

        // directly 
        display();
    }
}