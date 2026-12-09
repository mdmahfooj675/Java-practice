package oops_class_lecture;

// wap to calculate area of circle tringle rectangle and square using 

class Area {
    double circle_area (int radius) {
        return 3.14 * radius * radius;
    }

    int tringle_area(int base , int hight) {
        return (base * hight) / 2;
    }

    int square_area(int side) {
        return side * side;
    }

    int rectangle_area(int length , int breadth) {
        return length * breadth;
    }

}


public class problem {
    public static void main(String[] args) {
        Area ar = new Area();

        System.out.println(ar.circle_area(5));
        System.out.println(ar.tringle_area(5, 6));
        System.out.println(ar.square_area(6));
        System.out.println(ar.rectangle_area(4, 7));
    }
}