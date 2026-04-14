import java.io.*;

// Student class must implement Serializable
class Student implements Serializable {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class DeserializeDemo {
    public static void main(String[] args) {
        try {
            // Creating ObjectInputStream to read object
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream("student.txt"));

            // Deserializing object
            Student s = (Student) in.readObject();

            // Displaying data
            System.out.println("Student ID: " + s.id);
            System.out.println("Student Name: " + s.name);

            in.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
