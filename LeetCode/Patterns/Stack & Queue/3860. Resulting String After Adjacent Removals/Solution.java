class Solution {
    public String resultingString(String s) {
        Stack<Character> ch = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!ch.isEmpty()) {
                int diff = Math.abs(ch.peek() - c);

                if (diff == 1 || diff == 25) {
                    ch.pop();
                    continue;
                }
            }
            ch.push(c);
        }

        StringBuilder sb = new StringBuilder();

        while (!ch.isEmpty()) {
            sb.append(ch.pop());
        }

        return sb.reverse().toString();
    }
}
