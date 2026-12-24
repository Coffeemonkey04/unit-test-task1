public class Task3 {

    int countVowels(String input) {
        if (input == null || input.isEmpty()) return 0;

        int count = 0;
        String vowels = "aeiou";

        for (char c: input.toLowerCase().toCharArray()) {
            if (vowels.indexOf(c) != -1) count++;
        }
        return count;
    }
}
