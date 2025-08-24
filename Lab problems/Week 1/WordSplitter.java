import java.util.Scanner;
import java.util.Arrays;

class WordSplitter {
    public static String[] splitIntoWords(String text) {
        int wordCount = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ' || i == text.length() - 1) {
                wordCount++;
            }
        }
        String[] words = new String[wordCount];
        int start = 0;
        int wordIndex = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                words[wordIndex] = text.substring(start, i);
                start = i + 1;
                wordIndex++;
            } else if (i == text.length() - 1) {
                words[wordIndex] = text.substring(start, i + 1);
            }
        }
        return words;
    }

    public static boolean compareStringArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        
        String[] userSplit = splitIntoWords(text);
        String[] builtInSplit = text.split(" ");
        
        System.out.println("User-defined split: " + Arrays.toString(userSplit));
        System.out.println("Built-in split: " + Arrays.toString(builtInSplit));
        
        boolean areEqual = compareStringArrays(userSplit, builtInSplit);
        System.out.println("Are the arrays equal? " + areEqual);
        sc.close();
    }
}