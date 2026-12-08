class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long res = Long.MAX_VALUE;
        int res_index = 0;

        long start_sum = 0;
        long last_sum = 0;

        for (int val : nums) {
            last_sum += val;
        }

        for (int i = 0; i < n; i++) {
            start_sum += nums[i];
            last_sum -= nums[i];

            long avg_start_sum = start_sum / (i + 1);
            long avg_last_sum = (i == n - 1)
                                ? 0
                                : last_sum / (n - i - 1);
            
            long diff = Math.abs(avg_start_sum - avg_last_sum);

            if (diff < res) {
                res = diff;
                res_index = i;
            }                    
        }

        return res_index;
    }
}