/*Problem Statement:
Classes and Methods:
Students are expected to solve a problem statement to demonstrate the use of the class, object, and
methods.
 */
import java.util.*;

class Student {
    String name;
    int roll;
    float marks;

    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:");
        name = sc.nextLine();

        System.out.println("Enter roll no:");
        roll = sc.nextInt();

        System.out.println("Enter marks:");
        marks = sc.nextFloat();
    }

    void showData() {
        System.out.println("\nStudent Details");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Marks: " + marks);
    }
}

class Book {
    String title, author;
    int price;

    Book(String t) {
        title = t;
        author = "None";
        price = 0;
    }

    Book(String t, String a) {
        title = t;
        author = a;
        price = 0;
    }

    Book(String t, String a, int p) {
        title = t;
        author = a;
        price = p;
    }

    void showBook() {
        System.out.println(title + "  " + author + "  " + price);
    }
}

public class assignment6 {
    public static void main(String args[]) {

        Student s = new Student();
        s.getData();
        s.showData();

        System.out.println("\nBook Details:");
        Book b1 = new Book("Java");
        Book b2 = new Book("C Language", "Dennis");
        Book b3 = new Book("Python", "Guido", 500);

        b1.showBook();
        b2.showBook();
        b3.showBook();
    }
}
