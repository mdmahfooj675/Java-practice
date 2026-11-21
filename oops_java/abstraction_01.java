package oops_java;

// design stratgy using abstract 
// it's old method java has updated this to the interface

abstract class Bird {
    abstract void eat();
    abstract void fly();

    // this method is common for every bird class
    // do not need to declear this method for every bird class
    public void sleep() {
        System.out.println("bird is sleeping...");
    }
}

class Sparrow extends Bird {
    @Override
    void eat() {
        System.out.println("eat method calling...");
        System.out.println("sparrow eating...");
    }
    
    @Override 
    void fly() {
        System.out.println("fly method calling...");
        System.out.println("sparrow flying...");
    }

}

class crow extends Bird {
    @Override
    void eat() {
        System.out.println("eat method calling...");
        System.out.println("crow eating...");
    }
    
    @Override 
    void fly() {
        System.out.println("fly method calling...");
        System.out.println("crow flying...");
    }

}

public class abstraction_01 {
    public static void main(String[] args) {
        Bird b = new Sparrow();

        b.eat();
        System.out.println("-------------------");
        b.fly();
        System.out.println("-------------------");
        b.sleep();
        System.out.println("-------------------");
        
        b = new crow();
        b.eat();
        System.out.println("-------------------");
        b.fly();
        System.out.println("-------------------");
        b.sleep();

        System.out.println("code execution successfull");

    }
}
