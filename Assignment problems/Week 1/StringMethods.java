import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name (first and last name): ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your favorite programming language: ");
        String language = scanner.nextLine();

        System.out.print("Enter a sentence about your programming experience: ");
        String sentence = scanner.nextLine();

        int spaceIndex = fullName.indexOf(' ');
        String firstName = fullName.substring(0, spaceIndex);
        String lastName = fullName.substring(spaceIndex + 1);
        int charCount = sentence.replace(" ", "").length();
        String languageUpperCase = language.toUpperCase();

        System.out.println("\n--- Your Summary ---");
        System.out.println("Name: " + lastName + ", " + firstName);
        System.out.println("Favorite Language: " + languageUpperCase);
        System.out.println("Your sentence has " + charCount + " characters.");
        
        scanner.close();
    }
}