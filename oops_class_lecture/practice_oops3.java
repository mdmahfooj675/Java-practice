package oops_class_lecture;

import java.util.ArrayList;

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


public class practice_oops3 {

      static double average_Salary(ArrayList<Employee> employees) {
        int sum = 0;

        for (Employee emp : employees) {
        sum += emp.salary;
        }

        return (double) sum / employees.size();
    }
    
    public static void main(String[] args) {
        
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
    }
}