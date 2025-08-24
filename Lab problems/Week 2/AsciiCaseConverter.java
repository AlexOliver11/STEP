import java.util.Scanner;

public class AsciiCaseConverter {

    public static String toCustomUpperCase(String text) {
        StringBuilder upperCase = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 97 && ch <= 122) { 
                upperCase.append((char) (ch - 32));
            } else {
                upperCase.append(ch);
            }
        }
        return upperCase.toString();
    }

    public static String toCustomLowerCase(String text) {
        StringBuilder lowerCase = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 65 && ch <= 90) { 
                lowerCase.append((char) (ch + 32));
            } else {
                lowerCase.append(ch);
            }
        }
        return lowerCase.toString();
    }

    public static String toCustomTitleCase(String text) {
        StringBuilder titleCase = new StringBuilder();
        boolean isStartOfWord = true;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isWhitespace(ch)) {
                isStartOfWord = true;
                titleCase.append(ch);
            } else if (isStartOfWord) {
                if (ch >= 97 && ch <= 122) {
                    titleCase.append((char) (ch - 32));
                } else {
                    titleCase.append(ch);
                }
                isStartOfWord = false;
            } else {
                if (ch >= 65 && ch <= 90) {
                    titleCase.append((char) (ch + 32));
                } else {
                    titleCase.append(ch);
                }
            }
        }
        return titleCase.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text to convert:");
        String inputText = scanner.nextLine();

        String customUpper = toCustomUpperCase(inputText);
        String customLower = toCustomLowerCase(inputText);
        String customTitle = toCustomTitleCase(inputText);

        String builtInUpper = inputText.toUpperCase();
        String builtInLower = inputText.toLowerCase();

        System.out.println("\n--- Case Conversion Results ---");
        System.out.printf("%-15s | %-40s | %-40s | %s%n", "Case Type", "Custom Method Result", "Built-in Method Result", "Match?");
        System.out.println(new String(new char[120]).replace('\0', '-'));
        System.out.printf("%-15s | %-40s | %-40s | %s%n", "UPPERCASE", customUpper, builtInUpper, customUpper.equals(builtInUpper));
        System.out.printf("%-15s | %-40s | %-40s | %s%n", "lowercase", customLower, builtInLower, customLower.equals(builtInLower));
        System.out.printf("%-15s | %-40s | %-40s | %s%n", "Title Case", customTitle, "N/A", "N/A");

        scanner.close();
    }
}