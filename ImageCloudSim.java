mport javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ImageCloudSim{

    private static final String ALGORITHM = "AES";

    public static void main(String[] args) {
        try {
            String inputImagePath = "input/image.jpg";
            String encryptedPath = "encrypted/encrypted.enc";
            String decryptedPath = "decrypted/decrypted.jpg";

            KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
            keyGen.init(128);
            SecretKey secretKey = keyGen.generateKey();

            encryptImage(secretKey, inputImagePath, encryptedPath);
            System.out.println("Image encrypted successfully.");

            decryptImage(secretKey, encryptedPath, decryptedPath);
            System.out.println("Image decrypted successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void encryptImage(SecretKey key, String inputPath, String outputPath) throws Exception {
        byte[] imageBytes = Files.readAllBytes(Paths.get(inputPath));

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(imageBytes);

        Files.write(Paths.get(outputPath), encryptedBytes);
    }

    private static void decryptImage(SecretKey key, String inputPath, String outputPath) throws Exception {
        byte[] encryptedBytes = Files.readAllBytes(Paths.get(inputPath));

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

        Files.write(Paths.get(outputPath), decryptedBytes);
    }
}
