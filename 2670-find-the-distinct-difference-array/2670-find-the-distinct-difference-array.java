class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int[] rightFreq = new int[51];
        int[] leftFreq = new int[51];

        int left = 0;
        int right = 0;

        for(int num : nums) {
            if(rightFreq[num] == 0) {
                right++;
            }
            rightFreq[num]++;
        }

        for(int i = 0; i < n; i++) {
            if(leftFreq[nums[i]] == 0) {
                left++;
            }
            leftFreq[nums[i]]++;

            rightFreq[nums[i]]--;

            if(rightFreq[nums[i]] == 0) {
                right--;
            }

            ans[i] = left - right;
        }

        return ans;
    }
}