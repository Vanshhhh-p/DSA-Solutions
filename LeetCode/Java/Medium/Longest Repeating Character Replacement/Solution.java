class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxWindowSize = 0;

        for (int right = 0; right < s.length(); right++) {

            // Now updating the frequency of the current element
            freq[s.charAt(right) - 'A']++;

            // Updating the max frequency
            maxFreq = Math.max(maxFreq , freq[s.charAt(right) - 'A']);

            int windowSize = right - left + 1;

            // if the windowSize - maximum frequency is greater than k 
            // than we have to shrink the wwindow 
            if (windowSize - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            windowSize = right - left + 1;
            maxWindowSize = Math.max (maxWindowSize , windowSize);
        }

        return maxWindowSize;
    }
}