class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> st = new HashSet<>();
        for (int num : nums) {
            st.add(num);
        }

        int maxStreak = 0;
        for (int num : st) {
            if (!st.contains(num - 1)) {
                // num is starting point of the sequence
                int curr = num;  // 1
                int currStreak = 1;
                while (st.contains(curr + 1)) {
                    currStreak++;
                    curr++;
                }
                maxStreak = Math.max(maxStreak, currStreak);
            }
        }
        return  maxStreak;
    }
}