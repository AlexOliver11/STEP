import java.util.Scanner;

public class TextCalculator {

    public static double evaluateSimpleExpression(String expression) {
        String cleanExpression = "";
        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) != ' ') {
                cleanExpression += expression.charAt(i);
            }
        }
        
        int opCount = 0;
        for (char c : cleanExpression.toCharArray()) {
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                opCount++;
            }
        }
        
        double[] numbers = new double[opCount + 1];
        char[] operators = new char[opCount];
        
        int numIndex = 0;
        int opIndex = 0;
        String currentNumber = "";
        
        for (char c : cleanExpression.toCharArray()) {
            if (Character.isDigit(c) || c == '.') {
                currentNumber += c;
            } else {
                numbers[numIndex++] = Double.parseDouble(currentNumber);
                currentNumber = "";
                operators[opIndex++] = c;
            }
        }
        numbers[numIndex] = Double.parseDouble(currentNumber);

        for (int i = 0; i < opCount; i++) {
            if (operators[i] == '*' || operators[i] == '/') {
                double result = operators[i] == '*' ? numbers[i] * numbers[i+1] : numbers[i] / numbers[i+1];
                numbers[i] = result;
                
                for (int j = i + 1; j < opCount; j++) numbers[j] = numbers[j+1];
                for (int j = i; j < opCount - 1; j++) operators[j] = operators[j+1];
                
                opCount--;
                i--;
            }
        }

        double finalResult = numbers[0];
        for (int i = 0; i < opCount; i++) {
            if (operators[i] == '+') finalResult += numbers[i+1];
            if (operators[i] == '-') finalResult -= numbers[i+1];
        }
        return finalResult;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a mathematical expression (e.g., 10 + 5 * 2):");
        String expression = scanner.nextLine();
        
        System.out.println("\n--- Calculation Result ---");
        System.out.println("Original Expression: " + expression);
        
        try {
            double result = evaluateSimpleExpression(expression);
            System.out.println("Final Result: " + result);
        } catch (Exception e) {
            System.out.println("Error: Invalid expression format.");
        }
        
        scanner.close();
    }
}