class Solution {
    public int minimumPairRemoval(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();

        for (int num : nums) {
            arr.add(num);
        }

        int count = 0;

        while (true) {
            boolean sorted = true;

            for (int i = 1; i < arr.size(); i++) {
                if (arr.get(i - 1) > arr.get(i)) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) return count;

            int miniSum = Integer.MAX_VALUE;
            int j = 0;

            for (int i = 1; i < arr.size(); i++) {
                int sum = arr.get(i - 1) + arr.get(i);

                if (sum < miniSum) {
                    miniSum = sum;
                    j = i;
                }
            }

            arr.set(j - 1, miniSum);
            arr.remove(j);

            count++;
        }
    }
}