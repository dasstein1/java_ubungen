import java.sql.SQLException;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {
        try {
            Database db = new Database();
            db.createTable();

            for (int i = 0; i < 10; i++) {
                Student student = new Student(0, "ahif23", 12, "Hans", "Albers", "d", LocalDate.now());
                db.addStudent(student);
            }

            Student student = db.getStudentById(3);
            student.setFirstName("Mika");
            db.updateStudent(student);

            //db.deleteStudent(db.getStudentById(3));

            Student findByID = db.getStudentById(7);
            if (findByID != null) {
                System.out.println(findByID);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
