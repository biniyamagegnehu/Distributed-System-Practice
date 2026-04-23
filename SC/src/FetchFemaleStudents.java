import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchFemaleStudents {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/socketdb";
        String user = "root";
        String password = "";

        try {
            // Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // Create statement
            Statement stmt = conn.createStatement();

            // SQL query to fetch female students
            String query = "SELECT * FROM students WHERE gender = 'Female'";

            ResultSet rs = stmt.executeQuery(query);

            // Process result
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                int age = rs.getInt("age");
                String email = rs.getString("email");

                System.out.println("ID: " + id +
                        ", Name: " + firstName + " " + lastName +
                        ", Age: " + age +
                        ", Email: " + email);
            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}