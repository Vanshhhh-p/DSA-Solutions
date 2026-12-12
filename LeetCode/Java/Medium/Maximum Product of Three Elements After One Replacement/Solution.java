class Solution {
    public long maxProduct(int[] nums) {

        long max1 = 0, max2 = 0;

        long max = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        long max3 = Long.MIN_VALUE;
        long max4 = Long.MIN_VALUE;

        for (int num : nums) {

            long x = num;
            long abs = Math.abs(x);

            // Two largest absolute values
            if (abs > max1) {
                max2 = max1;
                max1 = abs;
            } else if (abs > max2) {
                max2 = abs;
            }

            // Three largest values
            if (x > max) {
                max3 = max4;
                max4 = max;
                max = x;
            } else if (x > max4) {
                max3 = max4;
                max4 = x;
            } else if (x > max3) {
                max3 = x;
            }

            // Two smallest values
            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        long original = Math.max(
            max * max4 * max3,
            max * min1 * min2
        );

        long replacement = max1 * max2 * 100000L;

        return Math.max(original, replacement);
    }
}