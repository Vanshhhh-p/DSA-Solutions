class Solution {
    static int gcd (int a , int b) {
        if (a == 0 || b == 0) return a;
        return gcd(b , a%b);
    }

    static int lcm (int a , int b) {
        return (a*b) / gcd (a , b);
    }
    public int smallestEvenMultiple(int n) {
        return lcm (2 , n);
    }
}