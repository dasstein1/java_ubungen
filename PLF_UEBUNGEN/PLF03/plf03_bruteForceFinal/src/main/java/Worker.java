import java.security.NoSuchAlgorithmException;

public class Worker implements Runnable {

    private Person person;
    private int personCounter = 0;

    public Worker(Person person) {
        this.person = person;
    }

    @Override
    public void run() {
        String token = person.firstName + person.lastName;
        String hashed = person.hashedPassword;

        for (char a = 'a'; a <= 'z'; a++) {
            for (char b = 'a'; b <= 'z'; b++) {
                for (char c = 'a'; c <= 'z'; c++) {
                    for (char d = 'a'; d <= 'z'; d++) {
                        for (char e = 'a'; e <= 'z'; e ++) {
                            char[] data = {a, b, c, d, e};
                            String dataString = new String(data);
                            String fullToken = token + dataString;

                            try {
                                String hash = App.toMD5(fullToken);

                                if (hash.equals(hashed)) {
                                    personCounter++;
                                    person.foundPassword = dataString;
                                }
                            }
                            catch (NoSuchAlgorithmException ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }
}
