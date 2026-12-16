package oops_class_lecture;


class Car {
    String brand;
    String model;
    int speed;

    void display (String brand , String model , int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;

        System.out.println("brnad name of the car : " + brand);
        System.out.println("model of the car : " + model);
        System.out.println("speed of the car : " + speed);
    }

    void start() {
        System.out.println("car is starting....");
    }

    void stop() {
        System.out.println("car is stop....");
    }
}


public class practice_oops2 {
    public static void main(String[] args) {
     
        // Create a Car class with brand, model and speed. Add methods to start and stop the car.
        Car c1 = new Car();

        c1.display("mercedes" , "M5" , 144);
        System.out.println("-----------------------------");
        
        c1.start();
        System.out.println("-----------------------------");

        c1.stop();
    }
}