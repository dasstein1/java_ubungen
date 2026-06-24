import java.security.NoSuchAlgorithmException;

public class Worker implements Runnable {

    public static Integer personCounter = 0;
    private Person person;

    public Worker(Person person) {
        this.person = person;
    }

    @Override
    public void run() {

        String fullNameToken = person.firstName + person.lastName;
        String passwordHash = person.hashedPassword;

        for (char a = 'a'; a <= 'z'; a++) {
            for (char b = 'a'; b <= 'z'; b++) {
                for (char c = 'a'; c <= 'z'; c++) {
                    for (char d = 'a'; d <= 'z'; d++) {
                        for (char e = 'a'; e <= 'z'; e ++) {
                            char[] data = {a, b, c, d, e};
                            String passwd = new String(data);
                            try {
                                String hash = App.toMD5(fullNameToken + passwd);

                                if (hash.equals(passwordHash)) {
                                    this.person.foundPassword = hash;
                                    personCounter++;
                                    if (personCounter % 10 == 0) {
                                        System.out.println(person);
                                    }
                                }
                            } catch (NoSuchAlgorithmException ex) {
                                throw new RuntimeException(ex);
                            }
                        }
                    }
                }
            }
        }
    }
}
