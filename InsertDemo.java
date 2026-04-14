import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDemo {
    public static void main(String[] args) {

        // Database details
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "root";

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(url, user, password);

            // SQL Insert Query
            String query = "INSERT INTO student (id, name) VALUES (?, ?)";

            // Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // Set values
            ps.setInt(1, 1);
            ps.setString(2, "Satyam Shukla");

            // Execute Query
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Data Inserted Successfully!");
            } else {
                System.out.println("Insert Failed!");
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}