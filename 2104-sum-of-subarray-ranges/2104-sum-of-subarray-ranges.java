
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long[] minLeft = new long[n];
        long[] minRight = new long[n];
        long[] maxLeft = new long[n];
        long[] maxRight = new long[n];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }

            minLeft[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }

            minRight[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        stack.clear();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }

            maxLeft[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }

            maxRight[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long minSum = 0;
        long maxSum = 0;

        for (int i = 0; i < n; i++) {
            minSum += nums[i] * minLeft[i] * minRight[i];
            maxSum += nums[i] * maxLeft[i] * maxRight[i];
        }

        return maxSum - minSum;
    }
}
