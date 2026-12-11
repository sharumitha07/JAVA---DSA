class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0;
        int k = 0;

        for (int j = 0; j < t.length(); j++) {

            if (k < s.length() && s.charAt(k) == t.charAt(j)) {
                k++;
            }

            k = Math.max(k, i + 1);

            if (i < s.length() && s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }

        return k >= s.length();
    }
}