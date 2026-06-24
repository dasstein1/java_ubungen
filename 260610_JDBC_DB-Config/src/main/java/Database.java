import lombok.extern.slf4j.Slf4j;

import java.sql.SQLException;
import java.sql.Statement;
@Slf4j
public class Database {
    private _01_DBAccess db;

    public Database(){
        db = _01_DBAccess.getInstance();
    }

    // your turn: create Methods to
    // * create a Student table (entity) (createTableStudent)
    // * create a Student entry (add Student)

    public void createTable() throws SQLException {
        log.info("Create database ... ");
        Statement statement = db.getStatement();
        statement.execute("DROP TABLE IF EXISTS student;");
        statement.execute(Student.createDatabaseTableString());
        statement.close();
        log.info(" ... done");
    }

    public void addStudent(Student s) throws SQLException {
        Statement statement = db.getStatement();
        s.insertInto(statement);
        statement.close();
    }

    public void updateStudent(Student s) throws SQLException {
        Statement statement = db.getStatement();
        s.update(statement);
        statement.close();
    }

    public void deleteStudent(Student s) throws SQLException {
        Statement statement = db.getStatement();
        s.delete(statement);
        statement.close();
    }

    public Student getStudentById(int id) throws SQLException {
        Statement statement = db.getStatement();
        return Student.getStudentbyID(statement, id);
    }
}
