import java.util.Scanner;

public class TextCompressor {

    private static final int MAX_CHARS = 256;

    public static String compressText(String text, char[] chars, String[] codes) {
        StringBuilder compressed = new StringBuilder();
        for (char textChar : text.toCharArray()) {
            boolean found = false;
            for (int i = 0; i < chars.length; i++) {
                if (chars[i] == textChar) {
                    compressed.append(codes[i]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                compressed.append(textChar); 
            }
        }
        return compressed.toString();
    }
    
    public static String decompressText(String compressedText, char[] chars, String[] codes) {
        StringBuilder decompressed = new StringBuilder();
        int i = 0;
        while (i < compressedText.length()) {
            boolean match = false;
            for (int j = 0; j < codes.length; j++) {
                if (codes[j] != null && compressedText.startsWith(codes[j], i)) {
                    decompressed.append(chars[j]);
                    i += codes[j].length();
                    match = true;
                    break;
                }
            }
            if (!match) {
                decompressed.append(compressedText.charAt(i));
                i++;
            }
        }
        return decompressed.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text to compress:");
        String originalText = scanner.nextLine();

        int[] frequencies = new int[MAX_CHARS];
        for (char ch : originalText.toCharArray()) {
            frequencies[ch]++;
        }
        
        char[] uniqueChars = new char[MAX_CHARS];
        String[] codes = new String[MAX_CHARS];
        int uniqueCount = 0;
        
        for(int i = 0; i < 10; i++) {
            int maxFreq = -1;
            char maxChar = 0;
            int maxIndex = -1;
            for(int j = 0; j < MAX_CHARS; j++) {
                if (frequencies[j] > maxFreq) {
                    maxFreq = frequencies[j];
                    maxChar = (char) j;
                    maxIndex = j;
                }
            }
            if (maxFreq > 0) {
                uniqueChars[uniqueCount] = maxChar;
                codes[uniqueCount] = Integer.toString(i);
                uniqueCount++;
                frequencies[maxIndex] = 0;
            }
        }
        
        String compressedText = compressText(originalText, uniqueChars, codes);
        String decompressedText = decompressText(compressedText, uniqueChars, codes);
        
        System.out.println("\n--- Compression Analysis ---");
        System.out.println("Original Text: " + originalText + " (Size: " + originalText.length() + ")");
        System.out.println("Compressed Text: " + compressedText + " (Size: " + compressedText.length() + ")");
        System.out.println("Decompressed Text: " + decompressedText);
        
        double ratio = (double) compressedText.length() / originalText.length();
        System.out.printf("Compression Ratio: %.2f (%.2f%% efficiency)%n", ratio, (1 - ratio) * 100);
        System.out.println("Decompression matches original: " + originalText.equals(decompressedText));
        
        scanner.close();
    }
}