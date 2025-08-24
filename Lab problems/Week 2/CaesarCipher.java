import java.util.Scanner;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();
        for (char character : text.toCharArray()) {
            if (character >= 'a' && character <= 'z') {
                int newPos = (character - 'a' + shift) % 26;
                if (newPos < 0) newPos += 26;
                encrypted.append((char) ('a' + newPos));
            } else if (character >= 'A' && character <= 'Z') {
                int newPos = (character - 'A' + shift) % 26;
                if (newPos < 0) newPos += 26;
                encrypted.append((char) ('A' + newPos));
            } else {
                encrypted.append(character);
            }
        }
        return encrypted.toString();
    }

    public static String decrypt(String encryptedText, int shift) {
        return encrypt(encryptedText, -shift);
    }

    public static void displayAsciiValues(String label, String text) {
        System.out.print(label + ": " + text + "\nASCII: ");
        for (char c : text.toCharArray()) {
            System.out.print((int) c + " ");
        }
        System.out.println("\n");
    }

    public static boolean validateDecryption(String originalText, String decryptedText) {
        return originalText.equals(decryptedText);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the text to encrypt:");
        String originalText = scanner.nextLine();

        System.out.print("Enter the shift value (e.g., 3): ");
        int shift = scanner.nextInt();

        System.out.println("\n--- Encryption Process ---");
        displayAsciiValues("Original Text ", originalText);

        String encryptedText = encrypt(originalText, shift);
        displayAsciiValues("Encrypted Text", encryptedText);

        String decryptedText = decrypt(encryptedText, shift);
        System.out.println("Decrypted Text: " + decryptedText);
        
        boolean isValid = validateDecryption(originalText, decryptedText);
        System.out.println("Decryption Validation: " + (isValid ? "SUCCESSFUL" : "FAILED"));

        scanner.close();
    }
}