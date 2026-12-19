class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1;
        int trap = 0;
        if(height == null || n ==0) return 0;
        int leftMax = height[left];
        int rightMax = height[right];
        while(left < right){
           if(leftMax < rightMax){
            left++;
            leftMax = Math.max(leftMax, height[left]);
           
            trap += leftMax - height[left]; 
           }
           else{
            right--;
            rightMax = Math.max(rightMax, height[right]);
            trap += rightMax - height[right];
           }
        }
        return trap;
    }
}