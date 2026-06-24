import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class _01_PasswordGenerator {

    public static void main(String[] args) {

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                "data.csv"
        );

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(",");

                if (tokens.length < 2) {
                    System.out.println("Ungültige Zeile: " + line);
                    continue;
                }

                String firstName = tokens[0].trim();
                String lastName = tokens[1].trim();

                // Beispiel Passwort
                String password = firstName + lastName + randomSuffix();

                String hash = toMD5(password);

                System.out.println(firstName + "," + lastName + "," + hash);
            }

        } catch (IOException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    public static String randomSuffix() {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int index = (int)(Math.random() * alphabet.length());
            sb.append(alphabet.charAt(index));
        }

        return sb.toString();
    }

    public static String toMD5(String token) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(
                messageDigest.digest(token.getBytes())
        );
    }
}