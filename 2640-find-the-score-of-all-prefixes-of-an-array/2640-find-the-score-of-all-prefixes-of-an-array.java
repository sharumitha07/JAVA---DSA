class Solution {
    public long[] findPrefixScore(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];

        int max = 0;
        long sum = 0;

        for(int i = 0; i < n; i++) {
            if(nums[i] > max) {
                max = nums[i];
            }

            int value = nums[i] + max;
            sum += value;

            ans[i] = sum;
        }

        return ans;
    }
}