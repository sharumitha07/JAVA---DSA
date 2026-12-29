 class Solution {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (hours[i] > 8) {
                prefix[i + 1] = prefix[i] + 1;
            } else {
                prefix[i + 1] = prefix[i] - 1;
            }
        }

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            if (stack.isEmpty() || prefix[i] < prefix[stack.peek()]) {
                stack.push(i);
            }
        }

        int max = 0;

        for (int j = n; j >= 0; j--) {
            while (!stack.isEmpty() &&
                   prefix[j] > prefix[stack.peek()]) {

                int i = stack.pop();
                max = Math.max(max, j - i);
            }
        }

        return max;
    }
}
