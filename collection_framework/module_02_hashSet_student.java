package collection_framework;

import java.util.HashSet;
import java.util.Objects;

public class module_02_hashSet_student {
    public int roll_no;
    public String name;

    public module_02_hashSet_student (int roll_no , String name) {
        this.roll_no = roll_no;
        this.name = name;
    }

    @Override 
    public String toString() {
        return "student {" + 
        "roll_no : " + roll_no + 
        ", name : '" + name +'\'' +
        '}'; 
    }

    @Override 
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        module_02_hashSet_student student = (module_02_hashSet_student) o;
        return roll_no == student.roll_no;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roll_no);
    }

    public static void main(String[] args) {
        HashSet< module_02_hashSet_student> set = new HashSet<>();

        module_02_hashSet_student s1 = new module_02_hashSet_student(1 , "mahfooj");
        module_02_hashSet_student s2 = new module_02_hashSet_student(1 , "mahfooj");
        module_02_hashSet_student s3 = new module_02_hashSet_student(1 , "mahfooj");
        module_02_hashSet_student s4 = new module_02_hashSet_student(10 , "mohan");

        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        System.out.println(set);
        System.out.println("size : " + set.size());

    }

}