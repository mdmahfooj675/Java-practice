// interface in java 
// object oriented programming in java

interface A {
    void a1();
}

interface B {
    void a1();
}

class C implements A , B {
    //@Override 
    public void a1() {
        System.out.println("child class implement A and B");
    }
}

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

public class practice {
    public static void main(String[] args) {
        
        // interface in java 
        C obj = new C();
        obj.a1();

        System.out.println("------------------------------");

        Calculator Obj = new MyCalculator();

        Obj.add(20, 10);
        Obj.subtract(20, 10);
        Obj.multiply(20, 10);
        Obj.divide(20, 10);
    }
}