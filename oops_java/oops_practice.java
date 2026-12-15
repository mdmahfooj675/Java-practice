package oops_java;
import java.util.ArrayList;

class Student{

    String name;
    int roll_no;
    String branch;

    void set_data(String name , int roll_no , String branch) {
        this.name = name;
        this.roll_no = roll_no;
        this.branch = branch;
    }

    public void display(){
        System.out.println("name of the student : " + name);
        System.out.println("roll no of the student : " + roll_no);
        System.out.println("branch of the student : " + branch);
    }

    void study() {
        System.out.println(name + "is studying hard....");
        System.out.println("this student belong to " + branch + " branch");
    }

    void sleep() {
        System.out.println(name + "is sleeping ....");
        System.out.println("this student belong to " + branch + " branch");
    }
}

// ==================================================================================================================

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

// ==================================================================================================================

class Employee {
    String name;
    int employee_id;
    int salary;

    void data(String name , int employee_id , int salary) {
        this.name = name;
        this.employee_id = employee_id;
        this.salary = salary;
    }

    void display_info() {
        System.out.println("name of the employee : " + name);
        System.out.println("employee id of the employee : " + employee_id);
        System.out.println("salary of the employee : " + salary);
    }
}
// ==================================================================================================================

class Book {
    String title;
    String author;
    String availability_status;
    int book_id;

    void setData(String title , String author , String avavailability_status , int book_id){
        this.title = title;
        this.author = author;
        this.availability_status = avavailability_status;
        this.book_id = book_id;
    }

    void show() {
        System.out.println("title of the book : " + title);
        System.out.println("author name of the book : " + author);
        System.out.println("availability status of book (yes / no ) : " + availability_status);
        System.out.println("book id : " + book_id);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    void showAllBooks() {
        for (Book book : books) {
            book.show();
            System.out.println("-----------------------------");
        }
    }

}

// ==================================================================================================================

// ==================================================================================================================


public class oops_practice {

    static double average_Salary(ArrayList<Employee> employees) {
        int sum = 0;

        for (Employee emp : employees) {
        sum += emp.salary;
        }

        return (double) sum / employees.size();
    }
        
    
    public static void main(String[] args) {


        // ==================================================================================================================

        // Design a College system containing multiple departments and students. Explain how you would organise the objects and their relationships.



        // ==================================================================================================================

        // Design a Library system containing multiple books. Each book should maintain its own title, author, ISBN and availability status.
        Library library = new Library();

        Book b1 = new Book();
        b1.setData("money", "james bond", "yes", 978-0-00-000001-1);
        library.addBook(b1);

        Book b2 = new Book();
        b2.setData("rich dad poor dad", "robert kiyosaki", "no", 978-0-00-000002-8);
        library.addBook(b2);

        library.showAllBooks();
        System.out.println("-----------------------------");

        // ============================================================================================================================== 

        // Create an Employee class with employee ID, name and salary. Create multiple employees and calculate the average salary.
        ArrayList<Employee> employees = new ArrayList<>();

        Employee e1 = new Employee();
        e1.data("mohan", 1532, 40000);
        employees.add(e1);

        Employee e2 = new Employee();
        e2.data("sohan", 5433, 45000);
        employees.add(e2);

        Employee e3 = new Employee();
        e3.data("priya", 4344, 50000);
        employees.add(e3);

        for (Employee emp : employees) {
            emp.display_info();
            System.out.println("-----------------------------");
        }

        System.out.println("Average salary: " + average_Salary(employees));

       System.out.println("=====================================================================");
    
        // ============================================================================================================================== 

        // Create a Car class with brand, model and speed. Add methods to start and stop the car.
        Car c1 = new Car();

        c1.display("mercedes" , "M5" , 144);
        System.out.println("-----------------------------");
        
        c1.start();
        System.out.println("-----------------------------");

        c1.stop();
        System.out.println("=====================================================================");

        // ==============================================================================================================================


       // Create a Student class with name, roll number and branch. Create three student objects and display their information.
       Student s1 = new Student();

       s1.set_data("mohan" , 15 , "CSE");
        System.out.println("-----------------------------");

       s1.display(); 
       System.out.println("-----------------------------");

       s1.study();
        System.out.println("-----------------------------");

        s1.sleep();
       System.out.println("=====================================================================");

        // ============================================================================================================================== 
        
    }
}