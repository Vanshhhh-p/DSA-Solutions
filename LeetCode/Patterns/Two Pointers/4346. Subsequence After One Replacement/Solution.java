class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        
        // Initialize with out-of-bounds sentinel values
        Arrays.fill(prefix, m);
        Arrays.fill(suffix, -1);

        int j = 0;
        // Earliest matching positions
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }
            if (j == m) break;
            prefix[i] = j++;
        }

        // Already a valid subsequence without any changes
        if (prefix[n - 1] < m) return true;

        j = m - 1;
        // Latest matching positions
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }
            if (j < 0) break;
            suffix[i] = j--;
        }

        // Try replacing each character s[i]
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            // Ensure both left and right matched validly and leave at least 1 char between them
            if (left < m && right > -1 && right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}
