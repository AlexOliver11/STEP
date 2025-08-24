import java.util.Scanner;
import java.util.ArrayList;

public class SimpleSpellChecker {

    // A simple dictionary of correct words
    private static final String[] DICTIONARY = {
        "hello", "world", "java", "programming", "is", "fun", "challenging", 
        "spell", "checker", "implementation", "correct", "misspelled"
    };

    // Method to split a sentence into words without using the built-in split()
    public static String[] extractWordsFromSentence(String sentence) {
        ArrayList<String> words = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();
        String lowerCaseSentence = sentence.toLowerCase() + " ";

        for (int i = 0; i < lowerCaseSentence.length(); i++) {
            char ch = lowerCaseSentence.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                currentWord.append(ch);
            } else {
                if (currentWord.length() > 0) {
                    words.add(currentWord.toString());
                    currentWord.setLength(0);
                }
            }
        }
        return words.toArray(new String[0]);
    }

    // Method to calculate a simple string distance between two words
    public static int calculateStringDistance(String word1, String word2) {
        int len1 = word1.length();
        int len2 = word2.length();
        
        // Simple distance for different lengths
        if (len1 != len2) {
            return Math.abs(len1 - len2);
        }
        
        // Count character differences for same length
        int diff = 0;
        for (int i = 0; i < len1; i++) {
            if (word1.charAt(i) != word2.charAt(i)) {
                diff++;
            }
        }
        return diff;
    }
    
    // Method to find the closest matching word from the dictionary
    public static String findClosestWord(String word, int[] outDistance) {
        int minDistance = Integer.MAX_VALUE;
        String suggestion = "";

        for (String dictWord : DICTIONARY) {
            int distance = calculateStringDistance(word, dictWord);
            if (distance < minDistance) {
                minDistance = distance;
                suggestion = dictWord;
            }
        }
        outDistance[0] = minDistance;
        return suggestion;
    }

    // Method to display spell check results in a tabular format
    public static void displaySpellCheckReport(String[] words) {
        System.out.println("\n--- Spell Check Report ---");
        String format = "%-20s | %-15s | %-20s | %-10s%n";
        System.out.printf(format, "Original Word", "Status", "Suggestion", "Distance");
        System.out.println(new String(new char[75]).replace('\0', '-'));
        
        for (String word : words) {
            int[] distance = new int[1];
            String suggestion = findClosestWord(word, distance);
            
            if (distance[0] == 0) {
                System.out.printf(format, word, "Correct", "-", "0");
            } else if (distance[0] <= 2) { // Acceptable suggestion range
                System.out.printf(format, word, "Misspelled", suggestion, distance[0]);
            } else {
                System.out.printf(format, word, "Misspelled", "Not Found", distance[0]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence to spell check:");
        String sentence = scanner.nextLine();
        
        String[] wordsToCheck = extractWordsFromSentence(sentence);
        displaySpellCheckReport(wordsToCheck);
        
        scanner.close();
    }
}