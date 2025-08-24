import java.util.Scanner;
import java.util.ArrayList;

public class TextFormatter {

    public static String justifyText(String text, int width) {
        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();
        ArrayList<String> currentLineWords = new ArrayList<>();
        int currentLength = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (currentLength + word.length() + currentLineWords.size() > width) {
                int spacesToDistribute = width - currentLength;
                int gaps = currentLineWords.size() - 1;
                
                if (gaps == 0) {
                    result.append(currentLineWords.get(0));
                    for(int k=0; k < spacesToDistribute; k++) result.append(" ");
                } else {
                    int spacesPerGap = spacesToDistribute / gaps;
                    int extraSpaces = spacesToDistribute % gaps;
                    for (int j = 0; j < currentLineWords.size(); j++) {
                        result.append(currentLineWords.get(j));
                        if (j < gaps) {
                            for (int k = 0; k < spacesPerGap; k++) result.append(" ");
                            if (extraSpaces > 0) {
                                result.append(" ");
                                extraSpaces--;
                            }
                        }
                    }
                }
                result.append("\n");
                currentLineWords.clear();
                currentLength = 0;
            }
            currentLineWords.add(word);
            currentLength += word.length();
        }
        
        // Handle the last line (left-aligned)
        result.append(String.join(" ", currentLineWords));
        return result.toString();
    }

    public static void displayFormattedText(String label, String text) {
        System.out.println("\n--- " + label + " ---");
        String[] lines = text.split("\n");
        for (int i = 0; i < lines.length; i++) {
            System.out.printf("%2d: %s (%d chars)%n", (i + 1), lines[i], lines[i].length());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the text to format:");
        String text = scanner.nextLine();

        System.out.print("Enter the desired line width: ");
        int width = scanner.nextInt();

        System.out.println("\nOriginal Text:\n" + text);

        String justifiedText = justifyText(text, width);
        displayFormattedText("Justified Text", justifiedText);
        
        scanner.close();
    }
}