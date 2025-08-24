import java.util.Scanner;

class WordMinMaxFinder {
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

    public static String[] splitIntoWords(String text) {
        String[] words = new String[10];
        int start = 0;
        int wordIndex = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                words[wordIndex] = text.substring(start, i);
                start = i + 1;
                wordIndex++;
            } else if (i == text.length() - 1) {
                words[wordIndex] = text.substring(start, i + 1);
                wordIndex++;
            }
        }
        String[] result = new String[wordIndex];
        for (int i = 0; i < wordIndex; i++) {
            result[i] = words[i];
        }
        return result;
    }

    public static String[][] getWordsAndLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findStringLength(words[i]));
        }
        return result;
    }

    public static int[] findShortestAndLongest(String[][] wordsAndLengths) {
        int minLength = Integer.MAX_VALUE;
        int maxLength = 0;
        int minIndex = -1;
        int maxIndex = -1;
        
        for (int i = 0; i < wordsAndLengths.length; i++) {
            int currentLength = Integer.parseInt(wordsAndLengths[i][1]);
            if (currentLength < minLength) {
                minLength = currentLength;
                minIndex = i;
            }
            if (currentLength > maxLength) {
                maxLength = currentLength;
                maxIndex = i;
            }
        }
        return new int[]{minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        
        String[] words = splitIntoWords(text);
        String[][] wordLengths = getWordsAndLengths(words);
        int[] minMaxIndexes = findShortestAndLongest(wordLengths);

        System.out.println("Shortest word: " + words[minMaxIndexes[0]] + " (length: " + findStringLength(words[minMaxIndexes[0]]) + ")");
        System.out.println("Longest word: " + words[minMaxIndexes[1]] + " (length: " + findStringLength(words[minMaxIndexes[1]]) + ")");

        sc.close();
    }
}