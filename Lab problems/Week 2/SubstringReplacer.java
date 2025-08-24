import java.util.Scanner;

public class SubstringReplacer {

    public static String manualReplace(String text, String toFind, String toReplace) {
        if (toFind.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        int startIndex = 0;
        int position = text.indexOf(toFind, startIndex);

        while (position != -1) {
            result.append(text.substring(startIndex, position));
            result.append(toReplace);
            startIndex = position + toFind.length();
            position = text.indexOf(toFind, startIndex);
        }

        result.append(text.substring(startIndex));
        return result.toString();
    }

    public static boolean compareWithBuiltIn(String text, String toFind, String toReplace, String manualResult) {
        String builtInResult = text.replace(toFind, toReplace);
        return manualResult.equals(builtInResult);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the main text:");
        String mainText = scanner.nextLine();

        System.out.println("Enter the substring to find:");
        String findSub = scanner.nextLine();

        System.out.println("Enter the replacement string:");
        String replaceSub = scanner.nextLine();

        String manualResult = manualReplace(mainText, findSub, replaceSub);
        System.out.println("\nResult from manual replacement: " + manualResult);

        String builtInResult = mainText.replace(findSub, replaceSub);
        System.out.println("Result from built-in replace(): " + builtInResult);
        
        boolean areResultsSame = compareWithBuiltIn(mainText, findSub, replaceSub, manualResult);
        System.out.println("\nDo the results match? " + areResultsSame);

        scanner.close();
    }
}