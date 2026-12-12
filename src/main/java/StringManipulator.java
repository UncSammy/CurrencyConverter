
public class StringManipulator {

    // Combine two strings
    public String concatenate(String str1, String str2) {
        return str1 + str2;
    }

    // Find string length
    public int findLength(String str) {
        return str.length();
    }

    // Convert to uppercase
    public String convertToUpperCase(String str) {
        return str.toUpperCase();
    }

    // Convert to lowercase
    public String convertToLowerCase(String str) {
        return str.toLowerCase();
    }

    // Check if string contains substring
    public boolean containsSubstring(String str, String subStr) {
        return str.contains(subStr);
    }
}
