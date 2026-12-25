class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // Getting sum for the starting window
        int sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];


        // Now applying the sliding window logic
        int maxSum = sum;
        int startingIndex = 0;
        int endingIndex = k;
        while (endingIndex < nums.length) {

            sum -= nums[startingIndex];
            startingIndex++;

            sum += nums[endingIndex];
            endingIndex++;

            maxSum = Math.max (maxSum , sum);
        }

        return (double)maxSum / k;
    }
}