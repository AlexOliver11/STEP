import java.util.Scanner;

public class StringManipulation1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String trimmed = input.trim();
        String replaced = trimmed.replace(' ', '_');
        String noDigits = "";
        for (int i = 0; i < replaced.length(); i++) {
            if (!Character.isDigit(replaced.charAt(i))) {
                noDigits += replaced.charAt(i);
            }
        }

        String[] words = noDigits.split("_");
        String joined = "";
        for (int i = 0; i < words.length; i++) {
            joined += words[i];
            if (i < words.length - 1) joined += " | ";
        }

        System.out.println(removePunctuation(joined));
        System.out.println(capitalizeWords(joined));
        System.out.println(reverseWordOrder(joined));
        countWordFrequency(joined);
    }

    public static String removePunctuation(String text) {
        String res = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetterOrDigit(ch) || ch==' ' || ch=='|') res += ch;
        }
        return res;
    }

    public static String capitalizeWords(String text) {
        String[] arr = text.split(" ");
        String res = "";
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() > 0) {
                res += Character.toUpperCase(arr[i].charAt(0)) + arr[i].substring(1).toLowerCase();
            }
            if (i < arr.length - 1) res += " ";
        }
        return res;
    }

    public static String reverseWordOrder(String text) {
        String[] arr = text.split(" ");
        String res = "";
        for (int i = arr.length - 1; i >= 0; i--) {
            res += arr[i];
            if (i > 0) res += " ";
        }
        return res;
    }

    public static void countWordFrequency(String text) {
        String[] arr = text.split(" ");
        for (int i = 0; i < arr.length; i++) {
            int count = 1;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i].equalsIgnoreCase(arr[j])) {
                    count++;
                    arr[j] = "";
                }
            }
            if (!arr[i].equals("")) {
                System.out.println(arr[i] + ": " + count);
            }
        }
    }
}
