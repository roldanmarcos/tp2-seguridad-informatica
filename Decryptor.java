import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.nio.file.*;

public class Decryptor {
    public static void decryptFile(String fileName, String keyHex) throws Exception {
        Path inputDir = Paths.get("para_descifrar");
        Path outputDir = Paths.get("resultado");

        Path inputFile = inputDir.resolve(fileName);
        Path outputFile = outputDir.resolve("descifrado_" + fileName.replace(".aes", ""));

        SecretKey key = new SecretKeySpec(hexToBytes(keyHex), "AES");

        try (FileInputStream fis = new FileInputStream(inputFile.toFile());
                FileOutputStream fos = new FileOutputStream(outputFile.toFile())) {

            byte[] iv = new byte[16];
            fis.read(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null)
                    fos.write(output);
            }
            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null)
                fos.write(outputBytes);
        }

        System.out.println("Archivo descifrado en: " + outputFile);
    }

    private static byte[] hexToBytes(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2)
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        return data;
    }
}