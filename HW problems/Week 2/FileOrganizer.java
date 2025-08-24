import java.util.Scanner;

public class FileOrganizer {

    public static String extractExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1).toLowerCase();
        }
        return "";
    }

    public static String categorizeFile(String extension) {
        switch (extension) {
            case "txt": case "doc": case "pdf": return "Documents";
            case "jpg": case "png": case "gif": return "Images";
            case "mp3": case "wav": return "Audio";
            case "mp4": case "mov": return "Videos";
            default: return "Unknown";
        }
    }

    public static String generateNewFileName(String originalName, String category) {
        String extension = extractExtension(originalName);
        String baseName = originalName.substring(0, originalName.lastIndexOf('.'));
        
        StringBuilder newName = new StringBuilder();
        newName.append(category).append("_").append(baseName);
        if (!extension.isEmpty()) {
            newName.append(".").append(extension);
        }
        return newName.toString();
    }

    public static void displayOrganizationReport(String[] fileNames) {
        System.out.println("\n--- File Organization Report ---");
        String format = "%-30s | %-15s | %-50s%n";
        System.out.printf(format, "Original Filename", "Category", "Suggested New Name");
        System.out.println(new String(new char[100]).replace('\0', '-'));

        for (String fileName : fileNames) {
            String trimmedName = fileName.trim();
            if (trimmedName.isEmpty() || trimmedName.lastIndexOf('.') <= 0) continue;
            
            String extension = extractExtension(trimmedName);
            String category = categorizeFile(extension);
            String newName = generateNewFileName(trimmedName, category);
            System.out.printf(format, trimmedName, category, newName);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter file names separated by commas:");
        String input = scanner.nextLine();
        String[] fileNames = input.split(",");
        
        displayOrganizationReport(fileNames);
        
        scanner.close();
    }
}