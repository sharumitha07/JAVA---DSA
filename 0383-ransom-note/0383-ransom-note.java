class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
        char[] a = ransomNote.toCharArray();
        char[] b = magazine.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        int j=0;

        for(int i=0;i<a.length;i++){
            while(j<b.length && b[j] < a[i]){
                j++;
                   
            }
            if(j == b.length || a[i] != b[j]){
                return false;
            }
            j++;
        
        }
        return true;
    
    }
}