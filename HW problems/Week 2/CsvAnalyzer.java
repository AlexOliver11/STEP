import java.util.Scanner;

public class CsvAnalyzer {

    public static String[][] parseCsvData(String csvText) {
        if (csvText.isEmpty()) return new String[0][0];
        
        int lineCount = 0;
        for (int i = 0; i < csvText.length(); i++) {
            if (csvText.charAt(i) == '\n') lineCount++;
        }
        
        String[][] data = new String[lineCount][];
        int rowIndex = 0;
        String currentLine = "";
        for (int i = 0; i < csvText.length(); i++) {
            char ch = csvText.charAt(i);
            if (ch == '\n') {
                if (!currentLine.isEmpty()) {
                    data[rowIndex++] = currentLine.split(",");
                }
                currentLine = "";
            } else {
                currentLine += ch;
            }
        }
        return data;
    }
    
    public static void displayFormattedData(String[][] data) {
        if (data.length == 0 || data[0] == null) return;
        
        int numColumns = 0;
        for(String[] row : data) if(row != null && row.length > numColumns) numColumns = row.length;

        int[] widths = new int[numColumns];
        for (int j = 0; j < numColumns; j++) {
            for (String[] row : data) {
                if (row != null && row.length > j && row[j].length() > widths[j]) {
                    widths[j] = row[j].length();
                }
            }
        }
        
        System.out.println("\n--- Formatted Data Table ---");
        for (String[] row : data) {
            if (row == null) continue;
            for (int j = 0; j < numColumns; j++) {
                String cell = (j < row.length) ? row[j].trim() : "";
                System.out.printf("| %-" + (widths[j] + 2) + "s", cell);
            }
            System.out.println("|");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter CSV data (e.g., Name,Age,City). End with an empty line:");
        
        String csvText = "";
        String line;
        while (scanner.hasNextLine() && !(line = scanner.nextLine()).isEmpty()) {
            csvText += line + "\n";
        }
        
        String[][] data = parseCsvData(csvText);
        displayFormattedData(data);
        System.out.println("\nTotal Records Processed: " + (data.length > 1 ? data.length - 1 : 0));
        
        scanner.close();
    }
}