package oops_class_lecture.inheritance_java;

interface A {
    void a1();
}

interface B {
    void a1();
}

class C implements A , B {
    // @Override 
    public void a1() {
        System.out.println("child class implement A and B");
    }
}

public class practice {
    public static void main(String[] args) {
        
        // interface in java 
        C obj = new C();
        obj.a1();

    }
}