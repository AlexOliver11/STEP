import java.util.Scanner;

public class PasswordStrengthAnalyzer {

    public static int[] analyzePasswordCharacters(String password) {
        int[] counts = new int[4]; // [uppercase, lowercase, digits, special]
        for (char ch : password.toCharArray()) {
            if (ch >= 65 && ch <= 90) counts[0]++;
            else if (ch >= 97 && ch <= 122) counts[1]++;
            else if (ch >= 48 && ch <= 57) counts[2]++;
            else if (ch >= 33 && ch <= 126) counts[3]++;
        }
        return counts;
    }

    public static String calculatePasswordStrength(String password, int[] counts) {
        int score = 0;
        if (password.length() > 8) score += (password.length() - 8) * 2;
        else if (password.length() < 8) score -= 10;
        for (int count : counts) if (count > 0) score += 10;
        String lowerPass = password.toLowerCase();
        if (lowerPass.contains("123") || lowerPass.contains("abc") || lowerPass.contains("qwerty")) score -= 15;
        if (score > 50) return "Strong";
        if (score > 20) return "Medium";
        return "Weak";
    }

    public static String generateStrongPassword(int length) {
        if (length < 8) length = 8;
        
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()_+-=[]{}|;:,.<>?";
        String allChars = upper + lower + digits + special;
        
        char[] password = new char[length];
        
        password[0] = upper.charAt((int)(Math.random() * upper.length()));
        password[1] = lower.charAt((int)(Math.random() * lower.length()));
        password[2] = digits.charAt((int)(Math.random() * digits.length()));
        password[3] = special.charAt((int)(Math.random() * special.length()));
        
        for (int i = 4; i < length; i++) {
            password[i] = allChars.charAt((int)(Math.random() * allChars.length()));
        }
        
        for (int i = length - 1; i > 0; i--) {
            int j = (int)(Math.random() * (i + 1));
            char temp = password[i];
            password[i] = password[j];
            password[j] = temp;
        }
        
        return new String(password);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter passwords to analyze, separated by commas:");
        String[] passwords = scanner.nextLine().split(",");
        
        System.out.println("\n--- Password Analysis Report ---");
        String format = "%-20s | %-8s | %-8s | %-8s | %-8s | %-10s%n";
        System.out.printf(format, "Password", "Length", "Upper", "Lower", "Digits", "Special");
        System.out.println(new String(new char[75]).replace('\0', '-'));

        for (String pass : passwords) {
            String trimmedPass = pass.trim();
            int[] counts = analyzePasswordCharacters(trimmedPass);
            String strength = calculatePasswordStrength(trimmedPass, counts);
            System.out.printf(format, trimmedPass, trimmedPass.length(), counts[0], counts[1], counts[2], counts[3]);
            System.out.println("Strength: " + strength);
        }

        System.out.print("\nEnter desired length for a new strong password: ");
        int length = scanner.nextInt();
        String newPassword = generateStrongPassword(length);
        System.out.println("Generated Strong Password: " + newPassword);
        
        scanner.close();
    }
}