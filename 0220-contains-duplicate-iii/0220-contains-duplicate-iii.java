class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

        TreeSet<Long> set = new TreeSet<>();
        int i = 0;

        for (int j = 0; j < nums.length; j++) {

            long num = nums[j];

            Long x = set.ceiling(num - valueDiff);

            if (x != null && x <= num + valueDiff) {
                return true;
            }

            set.add(num);

            if (j - i >= indexDiff) {
                set.remove((long) nums[i]);
                i++;
            }
        }

        return false;
    }
}