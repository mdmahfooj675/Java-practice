package oops_class_lecture.inheritance_java;

class Vehicle {
    void Vehicle_type() {
        System.out.println("this is a vehicle class");
    }
}

// inheritance for fare
interface Fare {
    default void fare_info() {
        System.out.println("fare information");
    }
}

// sub class 1-> single inheritance
class Car extends Vehicle {
    void car_type() {
        System.out.println("this is a car");
    }
}

// sub clas 2-> hybrid inheritance (extends class + implement interface)
class Bus extends Vehicle implements Fare {
    void bus_type() {
        System.out.println("this is a bus");
    }
}

public class hybrid_inheritance {
    public static void main(String[] args) {
        Car car = new Car();
        car.Vehicle_type(); // inherited from vehicle
        car.car_type(); // specific to car

        Bus bus = new Bus();
        bus.Vehicle_type(); // inherited from vehicle
        bus.bus_type(); // specify to bus
        bus.fare_info(); // from fare interface
    }
}
