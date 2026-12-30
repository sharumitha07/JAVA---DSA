
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int count = 0;
        int n = students.length;

        while (count < n) {
            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (students[i] == sandwiches[count]) {
                    students[i] = -1;
                    count++;
                    found = true;
                    break;
                }
            }

            if (!found) {
                return n - count;
            }
        }

        return 0;
    }
}
