public class StringArrays {
    public static String findLongestName(String[] names) {
        String longestName = "";
        for (String name : names) {
            if (name.length() > longestName.length()) {
                longestName = name;
            }
        }
        return longestName;
    }

    public static int countNamesStartingWith(String[] names, char letter) {
        int count = 0;
        String letterLower = String.valueOf(letter).toLowerCase();
        for (String name : names) {
            if (name.toLowerCase().startsWith(letterLower)) {
                count++;
            }
        }
        return count;
    }

    public static String[] formatNames(String[] names) {
        String[] formattedNames = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            int spaceIndex = name.indexOf(' ');
            String firstName = name.substring(0, spaceIndex);
            String lastName = name.substring(spaceIndex + 1);
            formattedNames[i] = lastName + ", " + firstName;
        }
        return formattedNames;
    }

    public static void main(String[] args) {
        String[] students = {"John Smith", "Alice Johnson", "Bob Brown", "Carol Davis", "David Wilson"};
        
        System.out.println("The longest name is: " + findLongestName(students));
        System.out.println("Number of names starting with 'A': " + countNamesStartingWith(students, 'A'));
        
        System.out.println("\nFormatted names:");
        String[] formatted = formatNames(students);
        for (String name : formatted) {
            System.out.println(name);
        }
    }
}