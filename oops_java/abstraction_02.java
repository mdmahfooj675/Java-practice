package oops_java;

import constructor_java.default_constructor;

// updated java code of interface design stratgy

interface Bird_behaviour {
    void fly();
    void eat();
    void sleep();

    // it is a common meethod for every bird class
    // do not need to declear this method for every bird class
    default void drink() {
        System.out.println("bird is drinking.....");
    }
}

interface bird {
    void walk();
    void chirp();
}

class owl implements Bird_behaviour , bird {
    @Override 
    public void fly() {
        System.out.println("fly method is calling...");
        System.out.println("owl is flying.");
    }

    @Override 
    public void eat() {
        System.out.println("eat method is calling...");
        System.out.println("owl is eating.");
    }

    @Override 
    public void sleep() {
        System.out.println("sleep method is calling...");
        System.out.println("owl is sleeping.");
    }

    @Override 
    public void walk() {
        System.out.println("walk method is calling...");
        System.out.println("owl is walking.");
    }

    @Override 
    public void chirp() {
        System.out.println("walk method is calling...");
        System.out.println("owl is chirping.");
    }

}

class parrot implements Bird_behaviour , bird {
    @Override 
    public void fly() {
        System.out.println("fly method is calling...");
        System.out.println("parrot is flying.");
    }

    @Override 
    public void eat() {
        System.out.println("eat method is calling...");
        System.out.println("parrot is eating.");
    }

    @Override 
    public void sleep() {
        System.out.println("sleep method is calling...");
        System.out.println("parrot is sleeping.");
    }

    @Override 
    public void walk() {
        System.out.println("walk method is calling...");
        System.out.println("parrot is walking.");
    }

    @Override 
    public void chirp() {
        System.out.println("walk method is calling...");
        System.out.println("parrot is chirping.");
    }
}

public class abstraction_02 {
    public static void main(String[] args) {

        Bird_behaviour b = new owl();
        bird B = new owl();
        
        b.eat();
        System.out.println("-------------------");

        b.fly();
        System.out.println("-------------------");

        b.sleep();
        System.out.println("-------------------");

        b.drink();
        System.out.println("-------------------");

        B.walk();
        System.out.println("-------------------");

        B.chirp();
        System.out.println("-------------------");

        b = new parrot();
        B = new parrot();

        b.eat();
        System.out.println("-------------------");

        b.fly();
        System.out.println("-------------------");

        b.sleep();
        System.out.println("-------------------");

        b.drink();
        System.out.println("-------------------");

        B.walk();
        System.out.println("-------------------");

        B.chirp();
        System.out.println("-------------------");

        System.out.println("code execution successfully....");

    }
  
}