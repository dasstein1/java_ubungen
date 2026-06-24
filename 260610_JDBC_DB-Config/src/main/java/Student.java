import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class Student {
    int id;
    String classId;
    int catalogId;
    String firstname;
    String lastname;
    String gender;
    LocalDate dateOfBirth;

    public Student(int id, String classId, int catalogId, String firstname, String lastname, String gender, LocalDate date) {
        this.id = id;
        this.classId = classId;
        this.catalogId = catalogId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
        this.dateOfBirth = date;
    }

    public Student() {}

    public static String createDatabaseTableString() {
        String sql = "CREATE TABLE IF NOT EXISTS " + Student.class.getSimpleName().toLowerCase() + "("
                + "id SERIAL PRIMARY KEY, "
                + "class_id VARCHAR(6) NOT NULL, "
                + "catalog_id INTEGER NOT NULL, "
                + "first_name VARCHAR(18) NOT NULL, "
                + "last_name VARCHAR(50) NOT NULL, "
                + "gender VARCHAR(1) NOT NULL, "
                + "date_of_birth DATE NOT NULL"
                + ");";

        return sql;
    }

    public String getSqlInsertInto() {
        return "INSERT INTO " + Student.class.getSimpleName().toLowerCase()
                + " (class_id, catalog_id, first_name, last_name, gender, date_of_birth) VALUES ("
                + "'" + classId + "', "
                + catalogId + ", "
                + "'" + firstname + "', "
                + "'" + lastname + "', "
                + "'" + gender + "', "
                + "'" + dateOfBirth + "'"
                + ");";
    }

    public void insertInto(Statement statement) throws SQLException {
        StringBuilder sql = new StringBuilder(getSqlInsertInto());

        sql.replace(sql.length() - 1, sql.length(), " ");
        sql.append(" RETURNING id;");

        ResultSet rs = statement.executeQuery(sql.toString());
        rs.next();
        this.id = rs.getInt("id");
    }

    public void update(Statement statement) throws SQLException {
        String sql = "UPDATE " + getClass().getSimpleName() + " SET "
                + "class_id = '" + classId + "', "
                + "first_name = '" + firstname + "', "
                + "last_name = '" + lastname + "', "
                + "gender = '" + gender + "', "
                + "date_of_birth = '" + Date.valueOf(dateOfBirth).toString() + "';";

        statement.execute(sql);
        statement.close();
    }

    public void setFirstName(String firstname) {
        this.firstname = firstname;
    }

    public void delete(Statement statement) throws SQLException {
        String sql = "DELETE from " + getClass().getSimpleName() +" WHERE id = '" + id + "';";
        int affectedCols = statement.executeUpdate(sql);
        statement.close();
    }

    public static Student getStudentbyID(Statement statement, int id) throws SQLException {
        String sql = "SELECT * from " + Student.class.getSimpleName() + " WHERE id = '" + id + "';";
        ResultSet result = statement.executeQuery(sql);

        if (result.next()) {
            return fromResultSet(result);
        }
        return null;
    }

    public static Student fromResultSet(ResultSet resultSet) throws SQLException {
        Student student = new Student();

        student.id = resultSet.getInt("id");
        student.classId = resultSet.getString("class_id");
        student.catalogId = resultSet.getInt("catalog_id");
        student.firstname = resultSet.getString("first_name");
        student.lastname = resultSet.getString("last_name");
        student.gender = resultSet.getString("gender");
        student.dateOfBirth = LocalDate.parse(resultSet.getString("date_of_birth"));

        return student;
    }
}
