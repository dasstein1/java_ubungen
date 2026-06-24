import lombok.extern.slf4j.Slf4j;
import java.sql.*;
import java.util.List;

@Slf4j

public class _01_JdbcStarter_CRUD {

    private Connection connection = null;

    public void connect(String dbName) throws SQLException {
        String host = "jdbc:postgresql://localhost:5432/";
        String user = "postgres";
        String pass = "geheim123";

        connection = DriverManager.getConnection(
                host + dbName,
                user,
                pass
        );
    }

    public void createDatabase(String name) throws SQLException{
        // SQL: create a CREATE Statememt
        // CREATE DATABASE <name>
        String sql = "CREATE DATABASE " + name + ";"; //SQL
        Statement statement = connection.createStatement();
        statement.execute(sql);
        statement.close();
    }

    public void createTable(String name) throws SQLException {
        // your turn: create a table (sql) with
        // id, first_name, last_name
        String sql = new String(
                "CREATE TABLE IF NOT EXISTS " + name +
                        " (id SERIAL PRIMARY KEY, first_name VARCHAR(50), last_name VARCHAR(50));" );

        Statement statement = connection.createStatement();
        statement.execute(sql);
        statement.close();
    }

    public void showContent() throws SQLException {
        String sql = "SELECT id, first_name, last_name FROM student;";

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);

        StringBuilder sb = new StringBuilder();

        while (resultSet.next()){
            int id = resultSet.getInt(1); // spalten position
            int idCol = resultSet.getInt("id"); // spalte by id
            String firstName = resultSet.getString(2);
            String lastName = resultSet.getString("last_name");
            sb.append("id: " + id + " ");
            sb.append("id_col: " + idCol + " ");
            sb.append("first: " + firstName + " ");
            sb.append("last: " + lastName + " ");
            sb.append("\n");
        }
        statement.close();
        log.info(sb.toString());
    }

    // your turn: create a methode to add a student into db
    public void addStudent(Student student) throws SQLException {
        //
        String sql = "INSERT INTO student" +
                "(first_name, last_name) VALUES" +
                "('" + student.firstName() + "', " +
                " '" + student.lastName() + "');";

        Statement statement = connection.createStatement();
        statement.execute(sql); // execute reicht, da ich keine Query absende
        statement.close();
    }

    public static void main(String[] args) {
        _01_JdbcStarter_CRUD jdbcStarter = new _01_JdbcStarter_CRUD();

        try {
            //jdbcStarter.connect("");
            //jdbcStarter.createDatabase("pos3a");
            //jdbcStarter.createDatabase("_3apos_student");

            jdbcStarter.connect("_3apos_student");
            // Already exists
            //jdbcStarter.createTable("students");

            jdbcStarter.showContent();
            jdbcStarter.addStudent(new Student("Alexander", "Zverev"));
            jdbcStarter.showContent();

            List<Student> students = readFromFile.readFromFile("persons.csv");
            students.stream().forEach(student -> {
                try {
                    jdbcStarter.addStudent(student);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
            jdbcStarter.showContent();
            // your turn: from internet: generate a csv file with first_name, lastname
            // and read them lin eby line and add the students into database.


            // your turn: the create table method should be refactored by some
            // magic from the class student. ALso the insert into statement should be
            // part od the class Student. Think about: How to join


            // Next task: DB-config from file -> die config steht in einer anderen datei; diese wird dann ausgelesen
            // config -> alles was wichtig für unsere Datenbank ist
        } catch(SQLException sqlex){
            System.out.println("SQL EX: Problems");
            sqlex.printStackTrace();
        }
    }
}
