class Solution {
    public int maxSubArray(int[] nums) {
        int CS=0;
        int mxSum=Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            CS+=nums[i];
            mxSum=Math.max(CS,mxSum);

            if(CS<0){
                CS=0;
            }
        }
        return mxSum;
        
    }
}