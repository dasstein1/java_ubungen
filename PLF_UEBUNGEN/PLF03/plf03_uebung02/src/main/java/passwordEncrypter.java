import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class passwordEncrypter {

    static void main() {

        String fileName = "data.csv";

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                fileName
        );

        try (BufferedReader br = Files.newBufferedReader(path)) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] tokens = line.split(";");

                String firstName = tokens[0];
                String lastName = tokens[1];
                String targetHash = tokens[2];

                String password = findPassword(firstName + lastName + targetHash);

                if(password != null) {
                    System.out.println("Password found" + tokens[0] + " " + tokens[1] + ": " + password);
                } else {
                    System.out.println("Password not found" + tokens[0] + " " + tokens[1] + ": " + tokens[2]);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static String findPassword(String firstName, String lastName, String targetHash) {

    }

    public static String toMD5(String token) throws NoSuchAlgorithmException{
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(
                messageDigest.digest(token.getBytes())
        );
    }


}
