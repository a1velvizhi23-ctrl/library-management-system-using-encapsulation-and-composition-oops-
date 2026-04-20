import java.io.*;
import java.util.*;
interface LibraryOperations {
    void issueBook(String studentName);
    void returnBook();
}


abstract class Book implements LibraryOperations {

    public String bookTitle;
    public String author;
    public boolean isIssued;

    
    Book(String bookTitle, String author) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.isIssued = false;
    }

    public void displayBookDetails() {
        System.out.println("Book Title : " + bookTitle);
        System.out.println("Author     : " + author);
        System.out.println("Issued     : " + isIssued);
    }

    abstract void category();
}
class TextBook extends Book {

    public String subject;

    TextBook(String title, String author, String subject) {
        super(title, author);
        this.subject = subject;
    }

    public void issueBook(String studentName) {
        if (!isIssued) {
            isIssued = true;
            System.out.println(bookTitle + " issued to " + studentName);
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void returnBook() {
        isIssued = false;
        System.out.println(bookTitle + " returned.");
    }

    void category() {
        System.out.println("Category : TextBook");
        System.out.println("Subject  : " + subject);
    }
}


class StoryBook extends Book {

    public String genre;

    StoryBook(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

    public void issueBook(String studentName) {
        if (!isIssued) {
            isIssued = true;
            System.out.println(bookTitle + " issued to " + studentName);
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void returnBook() {
        isIssued = false;
        System.out.println(bookTitle + " returned.");
    }

    void category() {
        System.out.println("Category : StoryBook");
        System.out.println("Genre    : " + genre);
    }
}

class Library {

    public String libraryName;
    public Book book;

    Library(String libraryName, Book book) {
        this.libraryName = libraryName;
        this.book = book;
    }

    public void displayLibraryDetails() {
        System.out.println("\nLibrary Name : " + libraryName);
        book.displayBookDetails();
        book.category();
    }
}

public class main {
    public static void main(String[] args) {

        TextBook tb = new TextBook(
                "Java Programming",
                "James Gosling",
                "Computer Science"
        );

        tb.issueBook("Priya");

        Library lib1 = new Library("City Library", tb);
        lib1.displayLibraryDetails();


        StoryBook sb = new StoryBook(
                "Harry Potter",
                "J.K. Rowling",
                "Fantasy"
        );

        sb.issueBook("Rahul");
        sb.returnBook();

        Library lib2 = new Library("Central Library", sb);
        lib2.displayLibraryDetails();
    }
}