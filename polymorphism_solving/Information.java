package polymorphism_solving;

// store the information of the student using method overloading
class Infor {
    void data (String name , int roll_no) {
        System.out.println("name of the student : " + name);
        System.out.println("roll_no of the student : " + roll_no);
    }

    void data (String name , int roll_no , String add ) {
        System.out.println("name of the student : " + name);
        System.out.println("roll_no of the student : " + roll_no);
        System.out.println("address of the student : " + add);
    }

    void data (String name , int roll_no ,String add , int mobile_no , String college) {
        System.out.println("name of the student : " + name);
        System.out.println("name of the student : " + roll_no);
        System.out.println("address of the student : " + add);
        System.out.println("mobile_no of the student : " + mobile_no);
        System.out.println("college name  of the student : " + college);
    }
}

public class Information {
    public static void main(String[] args) {
        Infor information = new Infor();
        
        System.out.println("student details are.....");
        information.data("mohan" , 34);
        System.out.println("-----------------------------");

        System.out.println("student details are.....");
        information.data("sohan" , 22 , "BHEL Bhopal");
        System.out.println("-----------------------------");

        System.out.println("student details are.....");
        information.data("manoj" , 66 , "t point " , 123456789 , "IES College");
        System.out.println("-----------------------------");

        System.out.println("code execution successfully....");
    }
}
