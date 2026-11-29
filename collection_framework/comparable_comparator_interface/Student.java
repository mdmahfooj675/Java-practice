package collection_framework.comparable_comparator_interface;

public class Student implements Comparable<Student> {
    public int age;
    public String name;
    public int weight;

    @Override 
    public String toString() {
        return "student {" +
                "age : " + age + 
                ", name : '" + name + '\'' +
                ", weight : " + weight + 
                '}';

    }
    
    public void set_age(int age) {
        this.age = age;
    }

    public void set_name(String name) {
        this.name = name;
    }

    public void set_weight(int weight) {
        this.weight = weight;
    }

    public int get_age() {
        return age;
    }

    public String get_name() {
        return name;
    }

    public int get_weight() {
        return weight;
    }

    public Student(int age , String name , int weight) {
        this.age = age;
        this.name = name;
        this.weight = weight;
    }

       // it sort based on the accending order
    // @Override 
    // public int compareTo(Student that) {
    //     // this method is called for current object
    //     // define sorting logic

    //     // sorting based on the age
    //     if (this.age == that.age) {
    //         return this.name.compareTo(that.name);
    //     }
    //     return Integer.compare(this.age, that.age);
    // }


    // it sort based on the decending order
    @Override 
    public int compareTo(Student that) {
        // this method is called for current object
        // define sorting logic

        // sorting based on the age with alphabetic order
        if (this.age == that.age) {
            return this.name.compareTo(that.name);
        }
        return Integer.compare(that.age, this.age);
    }
        
}