
class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        Stack<Integer> stack = new Stack<>();

        int remove = nums.length - k;

        for (int num : nums) {

            while (!stack.isEmpty() && remove > 0 &&
                   stack.peek() > num) {
                stack.pop();
                remove--;
            }

            stack.push(num);
        }

        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = stack.get(i);
        }

        return ans;
    }
}
