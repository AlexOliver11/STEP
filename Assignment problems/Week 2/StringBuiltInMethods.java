public class StringBuiltInMethods {
    public static void main(String[] args) {
        String sampleText = "  Java Programming is Fun and Challenging!  ";

        System.out.println(sampleText.length());
        String trimmed = sampleText.trim();
        System.out.println(trimmed.length());
        System.out.println(trimmed.charAt(5));
        System.out.println(trimmed.substring(5, 16));
        System.out.println(trimmed.indexOf("Fun"));
        System.out.println(trimmed.contains("Java"));
        System.out.println(trimmed.startsWith("Java"));
        System.out.println(trimmed.endsWith("!"));
        System.out.println(trimmed.toUpperCase());
        System.out.println(trimmed.toLowerCase());

        System.out.println("Vowels: " + countVowels(trimmed));
        findAllOccurrences(trimmed, 'a');
    }

    public static int countVowels(String text) {
        int c = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));
            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') c++;
        }
        return c;
    }

    public static void findAllOccurrences(String text, char target) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                System.out.println("Found at: " + i);
            }
        }
    }
}
