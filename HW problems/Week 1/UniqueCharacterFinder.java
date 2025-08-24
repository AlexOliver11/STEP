import java.util.Scanner;

public class UniqueCharacterFinder {
    public static int findStringLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static char[] findUniqueCharacters(String text) {
        char[] uniqueChars = new char[findStringLength(text)];
        int uniqueCount = 0;
        
        for (int i = 0; i < findStringLength(text); i++) {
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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = scanner.nextLine();
        
        char[] unique = findUniqueCharacters(userInput);
        
        System.out.print("Unique characters: ");
        for (char c : unique) {
            System.out.print(c);
        }
        System.out.println();
        
        scanner.close();
    }
}