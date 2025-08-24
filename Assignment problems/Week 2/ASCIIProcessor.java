import java.util.Scanner;

public class ASCIIProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            System.out.println(ch + " -> " + (int) ch + " : " + classifyCharacter(ch));
            if (Character.isLetter(ch)) {
                char t = toggleCase(ch);
                System.out.println("Toggle: " + t + " (" + (int)t + ")");
            }
        }

        System.out.println(caesarCipher(input, 2));
        displayASCIITable(65, 70);
        sc.close();
    }

    public static String classifyCharacter(char ch) {
        if (Character.isUpperCase(ch)) return "Uppercase";
        if (Character.isLowerCase(ch)) return "Lowercase";
        if (Character.isDigit(ch)) return "Digit";
        return "Special";
    }

    public static char toggleCase(char ch) {
        if (Character.isUpperCase(ch)) return (char)(ch + 32);
        if (Character.isLowerCase(ch)) return (char)(ch - 32);
        return ch;
    }

    public static String caesarCipher(String text, int shift) {
        String res = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                res += (char)(base + (ch - base + shift) % 26);
            } else {
                res += ch;
            }
        }
        return res;
    }

    public static void displayASCIITable(int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.println(i + " -> " + (char)i);
        }
    }
}
