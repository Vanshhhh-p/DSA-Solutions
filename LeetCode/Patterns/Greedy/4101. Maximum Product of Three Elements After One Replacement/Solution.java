class Solution {
    public long maxProduct(int[] nums) {

        long max1 = 0, max2 = 0;
        long max = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {

            long x = num;

            // Two largest absolute values
            long a = Math.abs(x);

            if (a >= max1) {
                max2 = max1;
                max1 = a;
            } else if (a > max2) {
                max2 = a;
            }

            // Three largest values
            if (x > max) {
                max = x;
            }

            // Two smallest values
            if (x <= min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        long ans = max1 * max2 * 100000L;

        // Maximum product using three original elements
        long[] top = new long[3];
        long[] bottom = new long[2];

        for (int num : nums) {
            long x = num;

            if (x >= top[0]) {
                top[2] = top[1];
                top[1] = top[0];
                top[0] = x;
            } else if (x >= top[1]) {
                top[2] = top[1];
                top[1] = x;
            } else if (x > top[2]) {
                top[2] = x;
            }

            if (x <= bottom[0]) {
                bottom[1] = bottom[0];
                bottom[0] = x;
            } else if (x < bottom[1]) {
                bottom[1] = x;
            }
        }

        long p1 = top[0] * top[1] * top[2];
        long p2 = top[0] * bottom[0] * bottom[1];

        return Math.max(ans, Math.max(p1, p2));
    }
}