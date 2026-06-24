import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class passwordThread implements Runnable{

    private final String firstName;
    private final String lastName;
    private final String hashedPassword;
    private final int start;
    private final int end;

    private final List<String> foundPasswords = new ArrayList<>();

    public passwordThread(String firstName, String lastName, String hashedPassword, int start, int end) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.hashedPassword = hashedPassword;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for(int i = start; i <= end; i++){
            String password = intToPassword(i);

            try {
                String hash = passwordEncrypter.toMD5(password);

                if (hash.equals(hashedPassword)) {
                    foundPasswords.add(password);
                    return;
                }

            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
    }

    public List<String> foundPasswords(){
        return foundPasswords;
    }

    public String intToPassword(int num) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int c = num % 26;
            sb.append((char) ('a' + c));
            num /= 26;
        }
        return sb.toString();
    }
}
