
class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int max = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int curr;

            if (i == n) {
                curr = 0;
            } else {
                curr = heights[i];
            }

            while (!stack.isEmpty() && heights[stack.peek()] > curr) {
                int height = heights[stack.pop()];

                int width;

                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                int area = height * width;
                max = Math.max(max, area);
            }

            stack.push(i);
        }

        return max;
    }
}
