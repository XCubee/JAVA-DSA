class Solution {

    public int solve(int m , int n , int i , int j , int[][] dp, int[][] grid){

        if(i>=m || j>=n){
            return (int) 1e9;
        }
        if(i==m-1 && j==n-1){
            return grid[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int down = solve(m,n,i+1,j,dp,grid);
        int right = solve(m,n,i,j+1,dp,grid);

        return dp[i][j]= grid[i][j]+Math.min(down,right);

    }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m+1][n+1];

        for(int[] row : dp){    
            Arrays.fill(row,-1);
        }

        return solve(m,n,0,0,dp,grid);
    }
}