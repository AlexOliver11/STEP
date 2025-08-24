import java.util.Scanner;

public class EmailAnalyzer {

    public static boolean isValidEmail(String email) {
        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');
        int dotAfterAtIndex = email.indexOf('.', atIndex);

        if (atIndex <= 0 || atIndex != lastAtIndex) {
            return false;
        }
        if (dotAfterAtIndex == -1 || dotAfterAtIndex < atIndex + 2) {
            return false;
        }
        if (email.endsWith(".")) {
            return false;
        }
        return true;
    }

    public static String extractUsername(String email) {
        int atIndex = email.indexOf('@');
        return email.substring(0, atIndex);
    }

    public static String extractDomain(String email) {
        int atIndex = email.indexOf('@');
        return email.substring(atIndex + 1);
    }

    public static void analyzeAndDisplayEmails(String[] emails) {
        System.out.println("\n--- Email Analysis Results ---");
        String format = "%-30s | %-15s | %-15s | %-10s%n";
        System.out.printf(format, "Email", "Username", "Domain", "Is Valid?");
        System.out.println(new String(new char[80]).replace('-', '-'));

        int validCount = 0;
        int totalUsernameLength = 0;
        
        for (String email : emails) {
            boolean isValid = isValidEmail(email.trim());
            if (isValid) {
                validCount++;
                String username = extractUsername(email.trim());
                String domain = extractDomain(email.trim());
                totalUsernameLength += username.length();
                System.out.printf(format, email.trim(), username, domain, "Yes");
            } else {
                System.out.printf(format, email.trim(), "N/A", "N/A", "No");
            }
        }
        
        System.out.println("\n--- Statistics ---");
        System.out.println("Total Emails Processed: " + emails.length);
        System.out.println("Valid Emails: " + validCount);
        System.out.println("Invalid Emails: " + (emails.length - validCount));
        if (validCount > 0) {
            double avgLength = (double) totalUsernameLength / validCount;
            System.out.printf("Average Username Length of Valid Emails: %.2f%n", avgLength);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter email addresses separated by commas:");
        String input = scanner.nextLine();
        
        String[] emails = input.split(",");
        
        analyzeAndDisplayEmails(emails);
        
        scanner.close();
    }
}