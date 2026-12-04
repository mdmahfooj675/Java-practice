package oops_class_lecture.inheritance_java;


// write a programe using interface that perform the arthematic operation
interface Calculator {
    void add(int a, int b);
    void subtract(int a, int b);
    void multiply(int a, int b);
    void divide(int a, int b);
}

    class MyCalculator implements Calculator {

    @Override
    public void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }

    @Override
    public void subtract(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }

    @Override
    public void multiply(int a, int b) {
        System.out.println("Multiplication: " + (a * b));
    }

    @Override
    public void divide(int a, int b) {
        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Cannot divide by zero");
        }
    }

}

public class Interface {
    public static void main(String[] args) {
        System.out.println("------------------------------");

        Calculator Obj = new MyCalculator();

        Obj.add(20, 10);
        Obj.subtract(20, 10);
        Obj.multiply(20, 10);
        Obj.divide(20, 10);
    }
}