import java.util.Scanner;

public class NestedLoopFrequency {
    public static String[][] findFrequency(String text) {
        char[] textArray = text.toCharArray();
        String[][] frequencies = new String[textArray.length][2];
        int count = 0;
        
        for (int i = 0; i < textArray.length; i++) {
            if (textArray[i] == '0') {
                continue;
            }
            int freq = 1;
            for (int j = i + 1; j < textArray.length; j++) {
                if (textArray[i] == textArray[j]) {
                    freq++;
                    textArray[j] = '0';
                }
            }
            frequencies[count][0] = String.valueOf(textArray[i]);
            frequencies[count][1] = String.valueOf(freq);
            count++;
        }
        
        String[][] result = new String[count][2];
        for (int i = 0; i < count; i++) {
            result[i] = frequencies[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = scanner.nextLine();
        
        String[][] frequencies = findFrequency(userInput);
        
        System.out.println("Character\tFrequency");
        for (String[] freq : frequencies) {
            System.out.println(freq[0] + "\t\t" + freq[1]);
        }
        
        scanner.close();
    }
}