package _01_normalBruteForce;

public class Person {

    public String firstName;
    public String lastName;
    public String hashedPassword;
    public String foundPassword;

    public Person(String line) {

        String[] tokens = line.split(";");

        this.firstName = tokens[0];
        this.lastName = tokens[1];
        this.hashedPassword = tokens[2];

    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", hashedPassword='" + hashedPassword + '\'' +
                ", foundPassword='" + foundPassword + '\'' +
                '}';
    }
}
