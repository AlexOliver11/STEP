import java.util.Scanner;

public class StringPerformanceAnalyzer {

    public static long testStringConcatenation(int iterations) {
        long startTime = System.currentTimeMillis();
        String testString = "";
        for (int i = 0; i < iterations; i++) {
            testString += "x";
        }
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    public static long testStringBuilder(int iterations) {
        long startTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("x");
        }
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    public static long testStringBuffer(int iterations) {
        long startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbf.append("x");
        }
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    public static void displayPerformanceResults(long timeString, long timeBuilder, long timeBuffer, int iterations) {
        System.out.println("\n--- Performance Comparison for " + iterations + " iterations ---");
        System.out.printf("%-20s | %-20s | %-20s%n", "Method Used", "Time Taken (ms)", "Memory Efficiency");
        System.out.println(new String(new char[70]).replace('\0', '-'));
        System.out.printf("%-20s | %-20d | %-20s%n", "String (+)", timeString, "Poor");
        System.out.printf("%-20s | %-20d | %-20s%n", "StringBuilder", timeBuilder, "Excellent");
        System.out.printf("%-20s | %-20d | %-20s%n", "StringBuffer", timeBuffer, "Excellent (Thread-safe)");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of iterations (e.g., 10000): ");
        int iterations = scanner.nextInt();

        long timeString = testStringConcatenation(iterations);
        long timeBuilder = testStringBuilder(iterations);
        long timeBuffer = testStringBuffer(iterations);
        
        displayPerformanceResults(timeString, timeBuilder, timeBuffer, iterations);

        scanner.close();
    }
}