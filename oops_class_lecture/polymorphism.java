package oops_class_lecture;

class Calculator {
    int add(int a , int b){
        return a + b;
    }

    int add(int a , int b , int c) {
    return a + b + c;
    }

    double add(double a , double b) {
        return a + b;
    }

}

class Student {
    public void studentId (int roll , String name) {
        System.out.println("roll : " + roll + " name : " + name);
    }

    public void studentId (String name , int roll) {
        System.out.println("name : " + name + " roll : " + roll);
    }

}


public class polymorphism {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(20 , 10));
        System.out.println(c.add(10 , 20 , 30));
        System.out.println(c.add(14.6 , 15.766));


        Student s = new Student();
        s.studentId(12, "mohan");
        s.studentId("sohan", 12);
    }
}