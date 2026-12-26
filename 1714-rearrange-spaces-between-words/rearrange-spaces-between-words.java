
class Solution {
    public String reorderSpaces(String text) {

        String[] words = text.trim().split("\\s+");

        int spaces = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                spaces++;
            }
        }

        int gaps = words.length - 1;

        if (gaps == 0) {
            return words[0] + " ".repeat(spaces);
        }

        int equalSpaces = spaces / gaps;
        int extraSpaces = spaces % gaps;

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            result.append(words[i]);

            if (i < gaps) {
                result.append(" ".repeat(equalSpaces));
            }
        }

        result.append(" ".repeat(extraSpaces));

        return result.toString();
    }
}
