class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i = 0, j = 0;
        int count = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            }
            else {
                count++;
                i++;
            }

            if (count > 1) {
                return false;
            }
        }

        return i == s.length();
    }
}