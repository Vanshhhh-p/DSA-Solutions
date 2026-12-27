class Solution {
    public int longestNiceSubarray(int[] nums) {
        int i = 0;
        int j = 0;

        int mask = 0;
        int windowLength = 0;

        while (j < nums.length) {

            while ((mask & nums[j]) != 0) {
                mask ^= nums[i];
                i++;
            }

            mask |= nums[j];

            windowLength = Math.max(windowLength, j - i + 1);

            j++;
        }

        return windowLength;
    }
}