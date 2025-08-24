

import java.util.Scanner;

class VowelConsonantAnalyzer {
    public static String checkCharType(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
        }
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }

    public static String[][] analyzeString(String str) {
        String[][] analysis = new String[str.length()][2];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            analysis[i][0] = String.valueOf(ch);
            analysis[i][1] = checkCharType(ch);
        }
        return analysis;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();
        
        String[][] analysis = analyzeString(text);

        System.out.println("Character\tType");
        for (int i = 0; i < analysis.length; i++) {
            System.out.println(analysis[i][0] + "\t\t" + analysis[i][1]);
        }

        sc.close();
    }
}