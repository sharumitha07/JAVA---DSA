class Solution {
    public int maximumLength(int[] nums) {

        int even = 0;
        int odd = 0;

        int alternate = 1;
        int prev = nums[0] % 2;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            if(i > 0 && nums[i] % 2 != nums[i-1] % 2) {
                alternate++;
            }
        }

        return Math.max(Math.max(even, odd), alternate);
    }
}