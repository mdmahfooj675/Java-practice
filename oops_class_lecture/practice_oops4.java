package oops_class_lecture;

import java.util.ArrayList;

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


public class practice_oops4 {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book();
        b1.setData("money", "james bond", "yes", 978-0-00-000001-1);
        library.addBook(b1);

        Book b2 = new Book();
        b2.setData("rich dad poor dad", "robert kiyosaki", "no", 978-0-00-000002-8);
        library.addBook(b2);

        library.showAllBooks();
        System.out.println("-----------------------------");
        
    }
}