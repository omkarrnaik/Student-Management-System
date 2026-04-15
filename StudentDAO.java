import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ─────────────────────────────────────────
    // INSERT
    // ─────────────────────────────────────────
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, roll_no, course, marks) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            ps.setString(3, student.getCourse());
            ps.setInt   (4, student.getMarks());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error adding student: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────
    // SELECT ALL
    // ─────────────────────────────────────────
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id ASC";
        try (Connection conn = DBConnection.getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt   ("id"),
                    rs.getString("name"),
                    rs.getString("roll_no"),
                    rs.getString("course"),
                    rs.getInt   ("marks")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching students: " + e.getMessage());
        }
        return list;
    }

    // ─────────────────────────────────────────
    // SELECT BY ID
    // ─────────────────────────────────────────
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt   ("id"),
                    rs.getString("name"),
                    rs.getString("roll_no"),
                    rs.getString("course"),
                    rs.getInt   ("marks")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching student by ID: " + e.getMessage());
        }
        return null;
    }

    // ─────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, roll_no=?, course=?, marks=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            ps.setString(3, student.getCourse());
            ps.setInt   (4, student.getMarks());
            ps.setInt   (5, student.getId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error updating student: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error deleting student: " + e.getMessage());
            return false;
        }
    }
}
