package collection_framework.comparable_comparator_interface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class main2_comparator_interface {
    public static void main(String[] args) {
          List<Student> student = new ArrayList<>();

        student.add(new Student(19 , "mohan" , 68));
        student.add(new Student(20 , "manoj", 58));
        student.add(new Student(21, "akash", 59));
        student.add(new Student(20, "vikash", 62));
        student.add(new Student(7, "billu", 13));

        System.out.println(student);
        System.out.println("---------------------");

        // Collections.sort(student , new Comparator<Student>() {
        //     @Override 
        //     public int compare(Student o1 , Student o2) {
        //         return Integer.compare(o1.weight , o2.weight);
        //     }
        // });

        Collections.sort(student , new weight_comparator());

        System.out.println(student);
        System.out.println("---------------------");
    }
}