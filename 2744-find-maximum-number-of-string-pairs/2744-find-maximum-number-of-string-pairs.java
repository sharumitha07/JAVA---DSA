class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        HashSet<String> set = new HashSet<>();
        int count = 0;

        for(int i = 0; i < words.length; i++){
            String reverse = "" + words[i].charAt(1) + words[i].charAt(0);

            if(set.contains(reverse)){
                count++;
            }
            else{
                set.add(words[i]);
            }
        }

        return count;
    }
}
