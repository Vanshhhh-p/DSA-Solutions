class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int j = 0;

        // Find earliest matching positions
        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            prefix[i] = j;
            j++;
        }

        if (j <= m && prefix[n - 1] != 0) {
            // handled below using a separate match check
        }

        // Find latest matching positions
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            suffix[i] = j;
            j--;
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {

            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}