
class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        find(1, k, n, new ArrayList<>());
        return ans;
    }

    public void find(int start, int k, int target, List<Integer> temp) {

        if (temp.size() == k && target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (target < 0 || temp.size() > k) {
            return;
        }

        for (int i = start; i <= 9; i++) {
            temp.add(i);

            find(i + 1, k, target - i, temp);

            temp.remove(temp.size() - 1);
        }
    }
}
