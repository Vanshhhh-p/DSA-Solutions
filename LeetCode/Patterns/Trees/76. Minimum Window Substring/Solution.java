class Solution {
    public String minWindow(String s, String t) {

        int n = s.length();

        if (t.length() > n) return "";

        HashMap<Character, Integer> mp = new HashMap<>();

        // Store frequency of t characters
        for (char c : t.toCharArray()) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        int requiredCount = t.length();
        int i = 0, j = 0;

        int windowSize = Integer.MAX_VALUE;
        int start_i = 0;

        while (j < n) {

            char ch = s.charAt(j);

            if (mp.containsKey(ch) && mp.get(ch) > 0) {
                requiredCount--;
            }

            if (mp.containsKey(ch)) {
                mp.put(ch, mp.get(ch) - 1);
            }

            while (requiredCount == 0) {

                // Calculate current window size
                int currWindowSize = j - i + 1;

                if (windowSize > currWindowSize) {
                    windowSize = currWindowSize;
                    start_i = i;
                }

                char leftChar = s.charAt(i);

                if (mp.containsKey(leftChar)) {

                    mp.put(leftChar, mp.get(leftChar) + 1);

                    if (mp.get(leftChar) > 0) {
                        requiredCount++;
                    }
                }

                i++;
            }

            j++;
        }

        return windowSize == Integer.MAX_VALUE
                ? ""
                : s.substring(start_i, start_i + windowSize);
    }
}
