class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int total = 0;

        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int max = 0;
            int count = 0;

            int temp = num;

            while(temp > 0) {
                int digit = temp % 10;

                if(digit > max) {
                    max = digit;
                }

                count++;
                temp = temp / 10;
            }

            int encrypted = 0;

            for(int j = 0; j < count; j++) {
                encrypted = encrypted * 10 + max;
            }

            total += encrypted;
        }

        return total;
    }
}