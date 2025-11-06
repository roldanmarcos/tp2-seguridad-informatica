public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso:");
            System.out.println("  java Main cifrar <archivo>");
            System.out.println("  java Main descifrar <archivo> <clave_hex>");
            return;
        }

        String action = args[0];
        String fileName = args[1];

        try {
            if (action.equalsIgnoreCase("cifrar")) {
                Encryptor.encryptFile(fileName);
            } else if (action.equalsIgnoreCase("descifrar")) {
                if (args.length < 3) {
                    System.out.println("Falta la clave para descifrar.");
                    return;
                }
                String keyHex = args[2];
                Decryptor.decryptFile(fileName, keyHex);
            } else {
                System.out.println("Acción desconocida: " + action);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}