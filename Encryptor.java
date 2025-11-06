import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.nio.file.*;
import java.security.SecureRandom;

public class Encryptor {
    public static void encryptFile(String fileName) throws Exception {
        Path inputDir = Paths.get("para_cifrar");
        Path outputDir = Paths.get("resultado");

        Path inputFile = inputDir.resolve(fileName);
        Path outputFile = outputDir.resolve(fileName + ".aes");

        SecretKey key = generateKey();
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        try (FileInputStream fis = new FileInputStream(inputFile.toFile());
                FileOutputStream fos = new FileOutputStream(outputFile.toFile())) {

            fos.write(iv);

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

        System.out.println("Archivo cifrado en: " + outputFile);
        System.out.println("Clave AES (hex): " + bytesToHex(key.getEncoded()));
    }

    private static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        return keyGen.generateKey();
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes)
            sb.append(String.format("%02x", b));
        return sb.toString();
    }
}