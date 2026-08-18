import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student student) {

        String sql = "INSERT INTO students (id, name, age, course, marks) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, student.getId());
            statement.setString(2, student.getName());
            statement.setInt(3, student.getAge());
            statement.setString(4, student.getCourse());
            statement.setDouble(5, student.getMarks());

            statement.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {

            System.out.println("Error while adding student.");
            e.printStackTrace();
        }
    }


    // VIEW ALL STUDENTS
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            boolean found = false;

            System.out.println("\n========== STUDENT LIST ==========");

            while (result.next()) {

                found = true;

                System.out.println("---------------------------------------");
                System.out.println("ID     : " + result.getInt("id"));
                System.out.println("Name   : " + result.getString("name"));
                System.out.println("Age    : " + result.getInt("age"));
                System.out.println("Course : " + result.getString("course"));
                System.out.println("Marks  : " + result.getDouble("marks"));
            }

            if (!found) {
                System.out.println("No students found.");
            }

            System.out.println("---------------------------------------");

        } catch (Exception e) {

            System.out.println("Error while fetching students.");
            e.printStackTrace();
        }
    }


    // SEARCH STUDENT
    public void searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                System.out.println("\nStudent Found!");
                System.out.println("---------------------------------------");
                System.out.println("ID     : " + result.getInt("id"));
                System.out.println("Name   : " + result.getString("name"));
                System.out.println("Age    : " + result.getInt("age"));
                System.out.println("Course : " + result.getString("course"));
                System.out.println("Marks  : " + result.getDouble("marks"));
                System.out.println("---------------------------------------");

            } else {

                System.out.println("Student not found.");
            }

        } catch (Exception e) {

            System.out.println("Error while searching student.");
            e.printStackTrace();
        }
    }


    // UPDATE STUDENT
    public void updateStudent(Student student) {

        String sql = "UPDATE students SET name = ?, age = ?, course = ?, marks = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setInt(2, student.getAge());
            statement.setString(3, student.getCourse());
            statement.setDouble(4, student.getMarks());
            statement.setInt(5, student.getId());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {

            System.out.println("Error while updating student.");
            e.printStackTrace();
        }
    }


    // DELETE STUDENT
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {

            System.out.println("Error while deleting student.");
            e.printStackTrace();
        }
    }
}