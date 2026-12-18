class Solution {
    public int maxArea(int[] height) {
       int maxWater=0;
       int start=0;
       int end=height.length-1;
       while(start<end){
        int width=end-start;
        int ht=Math.min(height[start],height[end]);
        int currentWater=width*ht;
        maxWater=Math.max(maxWater,currentWater);

        if(height[start]<height[end]){
            start++;
        }else{
            end--;
        }
       } 
        return maxWater;
    }
}