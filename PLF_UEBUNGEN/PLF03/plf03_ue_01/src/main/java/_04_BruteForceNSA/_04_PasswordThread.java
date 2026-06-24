package _04_BruteForceNSA;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class _04_PasswordThread implements Runnable {

    private final String firstName;
    private final String lastName;
    private final String targetHash;
    private final int start;
    private final int end;

    private final List<String> foundPasswords = new ArrayList<>();

    public _04_PasswordThread(String firstName, String lastName, String targetHash, int start, int end) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.targetHash = targetHash;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            String password = intIntoPassword(i);
            try {
                String hash = _04_PasswordEncrypter.toMD5(firstName + lastName + password);
                if (hash.equals(targetHash)) {
                    foundPasswords.add(password);
                    return;
                }
            } catch (NoSuchAlgorithmException ioex) {
                ioex.printStackTrace();
            }
        }
    }

    public List<String> getFoundPasswords() {
        return foundPasswords;
    }

    private String intIntoPassword(int num) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            int c = num % 26;
            sb.insert(0, (char) ('a' + c));
            num = num / 26;
        }
        return sb.toString();
    }
}
