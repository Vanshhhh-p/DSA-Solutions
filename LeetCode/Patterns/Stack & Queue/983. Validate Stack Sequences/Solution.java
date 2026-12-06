class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        boolean seq = true;
        int i = pushed[0];
        int j = popped[0];
        if (pushed.length == 1 && popped.length == 1) {
            if (pushed[0] == popped[0]) return true;
        }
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