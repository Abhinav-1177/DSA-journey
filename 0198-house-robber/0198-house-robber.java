class Solution {
    public int rob(int[] nums) {
        int []dp= new int[nums.length];
        Arrays.fill(dp,-1);
        return memoDP(nums.length-1,nums,dp);
    }
    public int memoDP(int i,int[] nums,int []dp){
        if(i<0) return 0;
        if(dp[i]!=-1) return dp[i];
        int p=nums[i]+memoDP(i-2,nums,dp);
        int np=memoDP(i-1,nums,dp);
        return dp[i]=Math.max(p,np);
    }
}