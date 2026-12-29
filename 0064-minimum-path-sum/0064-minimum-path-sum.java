class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m+1][n+1];

        dp[0][0]=grid[0][0];

        for(int col=1;col<n;col++){
            dp[0][col]=dp[0][col-1]+grid[0][col];
        }

        for(int row = 1;row<m;row++){
            dp[row][0]= dp[row-1][0]+grid[row][0];
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                int bottom = dp[i-1][j]+grid[i][j];
                int right = dp[i][j-1]+grid[i][j];
                dp[i][j]= Math.min(bottom,right);
            }
        }
        return dp[m-1][n-1];
    }
}