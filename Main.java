import java.util.Scanner;

class Student {
    String name;
    int age;
    int marks;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(); // object creation
        // //Assign the valuesṇ
        s1.name = "SATYAM";
        s1.age = 21;
        s1.marks = 80;

        // Display details
        s1.display();
    }
}