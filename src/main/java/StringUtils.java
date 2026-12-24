public class StringUtils {

    boolean isPalindrome(String input) {
        if (input == null) return false;
        String reversed =  new StringBuilder(input.toLowerCase()).reverse().toString();
        return reversed.equals(input.toLowerCase());
    }
}
