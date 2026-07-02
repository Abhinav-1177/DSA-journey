class Solution {
    public int climbStairs(int n) {
        int dp[] = new int[n+1];// we have to include the nth value
        Arrays.fill(dp,-1);
        dp[1]=1;
        if(n>1) dp[2]=2;
        return climb(n,dp);
    }
    int climb(int n, int[] dp){
        if(dp[n]!=-1) return dp[n];
        return dp[n]=climb(n-1,dp)+climb(n-2,dp);
    }
}