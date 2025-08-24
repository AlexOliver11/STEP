import java.util.Scanner;

public class TextProcessor {
    public static String cleanInput(String input) {
        input = input.trim();
        return input;
    }

    public static void analyzeText(String text) {
        int words = 0, chars = 0, sentences = 0;
        String longest = "";

        String[] arr = text.split(" ");
        words = arr.length;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') chars++;
            if (ch == '.' || ch == '!' || ch == '?') sentences++;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() > longest.length()) longest = arr[i];
        }

        System.out.println("Words: " + words);
        System.out.println("Sentences: " + sentences);
        System.out.println("Characters: " + chars);
        System.out.println("Longest word: " + longest);
    }

    public static String[] getWordsSorted(String text) {
        String[] arr = text.split(" ");
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].compareToIgnoreCase(arr[j]) > 0) {
                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String cleaned = cleanInput(input);
        analyzeText(cleaned);
        String[] sorted = getWordsSorted(cleaned);
        for (int i = 0; i < sorted.length; i++) {
            System.out.print(sorted[i] + " ");
        }
        System.out.println();
        String search = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i].equalsIgnoreCase(search)) {
                found = true;
                break;
            }
        }
        if (found) System.out.println("Found");
        else System.out.println("Not Found");
    }
}
