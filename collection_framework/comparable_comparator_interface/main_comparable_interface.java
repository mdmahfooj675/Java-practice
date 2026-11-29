package collection_framework.comparable_comparator_interface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Collections;

public class main_comparable_interface {
    public static void main(String[] args) {
        
        List<Student> student = new ArrayList<>();

        student.add(new Student(19 , "mohan" , 68));
        student.add(new Student(20 , "manoj", 58));
        student.add(new Student(21, "akash", 59));
        student.add(new Student(20, "vikash", 62));
        student.add(new Student(7, "billu", 13));

        System.out.println(student);

        System.out.println("---------------------");

        System.out.println("sort on the decending order....");
        Collections.sort(student);
        System.out.println(student);

        System.out.println("---------------------");

    }
}
