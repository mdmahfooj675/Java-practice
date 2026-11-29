package collection_framework.comparable_comparator_interface;
import java.util.Comparator;

public class weight_comparator implements Comparator<Student> {

    @Override 
    public int compare(Student o1 , Student o2 ) {
        return o1.weight - o2.weight;
    }

}

// package collection_framework.comparable_comparator_interface;

// import java.util.Comparator;

// public class weight_comparator implements Comparator<Student> {

//     @Override
//     public int compare(Student o1, Student o2) {
//         return Integer.compare(o1.weight, o2.weight);
//     }
// }