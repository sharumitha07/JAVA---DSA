
class Solution {
    public String robotWithString(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder ans = new StringBuilder();

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        int min = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            stack.push(ch);
            count[ch - 'a']--;

            while (min < 26 && count[min] == 0) {
                min++;
            }

            while (!stack.isEmpty() &&
                   (min == 26 || stack.peek() <= (char)('a' + min))) {
                ans.append(stack.pop());
            }
        }

        return ans.toString();
    }
}
