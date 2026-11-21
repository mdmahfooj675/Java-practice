package oops_java;

public class polymorphism {

    // method to add two integers
    int add(int a , int b) {
        return a + b;
    }

    // overloading method to add three integers
    int add(int a , int b , int c) {
        return a + b + c;
    }

    // again overloading to add different data members
    double add(int a , int b , int c , double d) {
        return a + b + c + d;
    }
}

class Calculator {

    // method of add two integers value
    int sum (int p , int q) {
        return p + q;
    }

    // overloading method to add three integers
    int sum (int p , int q , int r) {
        return p + q + r;
    }

    // again overloading to add different data members
    double sum (int p , int q , int r , double s) {
        return p + q + r + s;
    }
}

// code based on the runtime polymorphism
// function overloading and dynamic method dispatch(upcasting)

class shape {
    public void draw() {
        System.out.println("genreic shape drawing...");
        System.out.println("shape class calling....");
    }
}

class circle {
    public void draw() {
        System.out.println("circle shape drawing...");
        System.out.println("circle class calling....");
    }
}

class rect {
    public void draw() {
        System.out.println("rectangle shape drawing...");
        System.out.println("rect class calling....");
    }
}

class polymerphism {
    public static void main(String[] args) {
        polymorphism p = new polymorphism();

        System.out.println("addition of two integers : " + p.add(3 , 5));
        System.out.println("addition of three integers : " + p.add(5 , 6 , 9));
        System.out.println("addition of different data type : " + p.add(5 , 10 , 15 , 5.4));

        System.out.println("----------------------------");

        Calculator c = new Calculator();

        System.out.println("sum of two integers : " + c.sum(5 , 9));
        System.out.println("sum of three integers : " + c.sum(10 , 20 ,30));
        System.out.println("sum of different data type : " + c.sum(10 , 4 , 4 , 9.7));

        System.out.println("----------------------------");

        // runtime polymorphhism
        circle C = new circle();

        System.out.println("function overloading calling...");
        C.draw();
        System.out.println("----------------------------");
        
        // runtime polymorphism
        rect r = new rect();

        System.out.println("function over loading calling....");
        r.draw();
        System.out.println("----------------------------");

        System.out.println("code execution successfully....");
    }
}