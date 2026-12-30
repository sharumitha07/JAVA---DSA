
class Solution {
    public String clearStars(String s) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return b[1] - a[1];
        });

        boolean[] removed = new boolean[s.length()];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '*') {
                int[] curr = pq.poll();
                removed[curr[1]] = true;
                removed[i] = true;
            } else {
                pq.offer(new int[]{ch, i});
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (!removed[i]) {
                ans.append(s.charAt(i));
            }
        }

        return ans.toString();
    }
}
