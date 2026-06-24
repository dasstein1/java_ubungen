package _02_bruteForce;

public class Person {

    public String firstName;
    public String lastName;
    public String hashedPassword;
    public String foundPassword;

    public Person(String line) {
        String[] fields = line.split(";");

        this.firstName = fields[0].trim();
        this.lastName = fields[1].trim();
        this.hashedPassword = fields[2].trim();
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
