
class Solution {
    public String thousandSeparator(int n) {

        String s = String.valueOf(n);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            result.append(s.charAt(i));

            if ((s.length() - i - 1) % 3 == 0 && i != s.length() - 1) {
                result.append(".");
            }
        }

        return result.toString();
    }
}
