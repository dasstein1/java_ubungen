import java.security.NoSuchAlgorithmException;

public class Worker implements Runnable {

    private Person person;
    public static Integer personCounter = 0;

    public Worker(Person person) {
        this.person = person;
    }

    @Override
    public void run() {

        String hashPass = person.hash;
        String token = person.firstName + person.lastName;

        for (char a = 'a'; a <= 'z'; a++) {
            for (char b = 'a'; b <= 'z'; b++) {
                for (char c = 'a'; c <= 'z'; c++) {
                    for (char d = 'a'; d <= 'z'; d++) {
                        for (char e = 'a'; e <= 'z'; e ++) {
                            char data[] = {a, b, c, d, e};

                            String passwd =  new String(data);
                            String hashPassSearch = token + passwd;

                            try {
                                String foundPass = BruteForceExperiment.toMd5(hashPassSearch);

                                if (foundPass.equals(hashPass)) {
                                    person.foundPassword = passwd;
                                    personCounter++;

                                    if (personCounter % 100 == 0) {
                                        System.out.println(person);
                                    }

                                    return;
                                }
                            } catch (NoSuchAlgorithmException nsae) {
                                throw new RuntimeException(nsae);
                            }
                        }
                    }
                }
            }
        }
    }
}
