package _01_normalBruteForce;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

public class Worker implements Runnable {

    private final Person person;
    public int personCounter = 0;

    public Worker(Person person) {
        this.person = person;
    }

    @Override
    public void run() {

        String token1 = person.firstName + person.lastName;
        String hashPass = person.hashedPassword;

        for (char a = 'a'; a <= 'z'; a++) {
            for (char b = 'a'; b <= 'z'; b++) {
                for (char c = 'a'; c <= 'z'; c++) {
                    for (char d = 'a'; d <= 'z'; d++) {
                        for (char e = 'a'; e <= 'z'; e ++) {
                            char[] data = {a,b,c,d,e};
                            String hash = new String(data);

                            String hashPassword = token1 + hash;

                            try {
                                String foundPass = App.toMd5(hashPassword);

                                if (foundPass.equals(hashPass)) {
                                    personCounter++;
                                    person.foundPassword = foundPass;

                                    System.out.println(person.foundPassword);
                                }
                            }
                            catch (NoSuchAlgorithmException i) {
                                i.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }
}
