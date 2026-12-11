class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        find("",0,0,n);
        return ans;
    }
    public void find(String temp, int open, int close, int n){
        if(temp.length() == 2*n){
            ans.add(temp);
            return;
        }
        if(open<n){
            find(temp + "(", open+1,close,n);
  
        }
        if(close<open){
            find(temp + ")",open,close+1,n);
        }

    }
}