class Solution {
    public int minPathSum(int[][] grid) {
        int m= grid.length;
        int n= grid[0].length;
        int [][]dp=new int[m][n];
        for(int[] i:dp){
            Arrays.fill(i,-1);
        }
        return  memoDP(m-1,n-1,grid,dp);
    }
    int memoDP(int i, int j, int [][] grid, int [][] dp){
        if(i==0 && j==0)  return grid[i][j];
        if(i<0 || j<0) return Integer.MAX_VALUE;
        if(dp[i][j]!=-1) return dp[i][j];

        return dp[i][j]=grid[i][j] + Math.min(memoDP(i-1,j,grid,dp),memoDP(i,j-1,grid,dp));

    }
}