class Solution {
    static int gcd(int a , int b) {
        if (a == 0 || b == 0) return a;
        return gcd(b , a %b);
    }
    public int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i : nums) {
            if (i < min) {
                min = i;
            }

            if (i > max) {
                max = i;
            }
        }

        return gcd(min , max);
    }
}