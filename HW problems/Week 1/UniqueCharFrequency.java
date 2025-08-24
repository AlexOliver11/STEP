import java.util.Scanner;

public class UniqueCharFrequency {
    public static char[] findUniqueCharacters(String text) {
        char[] uniqueChars = new char[text.length()];
        int uniqueCount = 0;
        
        for (int i = 0; i < text.length(); i++) {
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                uniqueChars[uniqueCount] = text.charAt(i);
                uniqueCount++;
            }
        }
        
        char[] result = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = uniqueChars[i];
        }
        return result;
    }

    public static String[][] getUniqueCharFrequencies(String text) {
        char[] unique = findUniqueCharacters(text);
        String[][] frequencies = new String[unique.length][2];
        
        for (int i = 0; i < unique.length; i++) {
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (unique[i] == text.charAt(j)) {
                    count++;
                }
            }
            frequencies[i][0] = String.valueOf(unique[i]);
            frequencies[i][1] = String.valueOf(count);
        }
        return frequencies;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = scanner.nextLine();
        
        String[][] frequencies = getUniqueCharFrequencies(userInput);
        
        System.out.println("Character\tFrequency");
        for (String[] freq : frequencies) {
            System.out.println(freq[0] + "\t\t" + freq[1]);
        }
        
        scanner.close();
    }
}