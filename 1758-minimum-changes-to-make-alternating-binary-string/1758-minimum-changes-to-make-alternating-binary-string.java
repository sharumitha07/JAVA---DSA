class Solution {
    public int minOperations(String s) {
        char[] ch = s.toCharArray();
        int n = ch.length;

        int count1 = 0;
        int count2 = 0;

        for(int i=0;i<n;i++){
            if(ch[i] != (i%2 ==0 ? '0' : '1')){
                count1 ++;
            }
            if(ch[i] != (i%2 ==0 ? '1' : '0')){
                count2++;
            }
        }
        return Math.min(count1, count2);
    }
}