class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {

            char ch = s.charAt(i);

            if (ch == t.charAt(j) || 
                (char)('a' + (ch - 'a' + 1) % 26) == t.charAt(j)) {

                i++;
                j++;
            } 
            else {
                j++;
            }
        }

        return i == s.length();
    }
}