class Solution {

    public int solve(int m , int n , int i , int j, int[][] dp ){
        // base case 
        if(i==m-1 && j==n-1){
            return 1 ;
        }
        if(i<0 || i>=m || j<0 || j>=n){
            return 0;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int bottom = solve(m,n,i+1,j,dp);
        int right = solve(m,n,i,j+1,dp);
        return dp[i][j]= bottom+right;
    }


    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];

        for(int[] row : dp){
            Arrays.fill(row,-1);

            
        }
        return solve(m,n,0,0, dp);
    }
}