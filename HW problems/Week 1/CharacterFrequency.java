import java.util.Scanner;

public class CharacterFrequency {
    public static String[][] getCharacterFrequencies(String text) {
        int[] frequency = new int[256];
        int uniqueCount = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (frequency[ch] == 0) {
                uniqueCount++;
            }
            frequency[ch]++;
        }
        
        String[][] charFrequencies = new String[uniqueCount][2];
        int index = 0;
        
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                charFrequencies[index][0] = String.valueOf((char)i);
                charFrequencies[index][1] = String.valueOf(frequency[i]);
                index++;
            }
        }
        return charFrequencies;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = scanner.nextLine();
        
        String[][] frequencies = getCharacterFrequencies(userInput);
        
        System.out.println("Character\tFrequency");
        for (String[] freq : frequencies) {
            System.out.println(freq[0] + "\t\t" + freq[1]);
        }
        
        scanner.close();
    }
}