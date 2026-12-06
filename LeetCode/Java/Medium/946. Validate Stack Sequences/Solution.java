class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        boolean seq = true;
        int i = pushed[0];
        int j = popped[0];
        Stack<Integer> st = new Stack<>();
        while (i != pushed.length && j != popped.length) {
            if (pushed[i] != popped[i]) {
                st.push(pushed[i]);
                i++;
            }
            else {
                st.pop();
                i++;
                j++;
            }
        }
        if (st.isEmpty()) return seq;
        else return seq == false;
    }
}