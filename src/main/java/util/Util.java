
package util;

/**
 * Utility class containing the definition and conditions for the toTitleCase method
 * @author Elisei Lutcenko
 * @version 1.0
 */

public class Util {
    public static String toTitleCase(String str) {
        if (str == null || str.isBlank()) {
            return str;
        }

        String[] words = str.trim().split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1).toLowerCase());
                }
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}