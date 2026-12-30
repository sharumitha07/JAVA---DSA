
class Solution {
    public int countCollisions(String directions) {
        Stack<Character> stack = new Stack<>();
        int count = 0;

        for (int i = 0; i < directions.length(); i++) {
            char ch = directions.charAt(i);

            if (ch == 'R') {
                stack.push(ch);
            } 
            else if (ch == 'S') {
                while (!stack.isEmpty() && stack.peek() == 'R') {
                    stack.pop();
                    count++;
                }

                stack.push(ch);
            } 
            else {
                if (!stack.isEmpty() && stack.peek() == 'R') {
                    stack.pop();
                    count += 2;

                    while (!stack.isEmpty() && stack.peek() == 'R') {
                        stack.pop();
                        count++;
                    }

                    stack.push('S');
                } 
                else if (!stack.isEmpty() && stack.peek() == 'S') {
                    count++;
                }
            }
        }

        return count;
    }
}
