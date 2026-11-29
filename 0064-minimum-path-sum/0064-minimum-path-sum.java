class Solution {
    // private int solve(int[][] grid, int m, int n, int[][] dp){
    //     if(m==0 && n==0){
    //         return grid[0][0];
    //     }
    //     if(m<0 || n<0){
    //         return Integer.MAX_VALUE;
    //     }
    //     if(dp[m][n]!=-1){
    //         return dp[m][n];
    //     }
    //     int op1=solve(grid,m-1,n,dp);
    //     int op2=solve(grid,m,n-1,dp);
    //     return dp[m][n]= grid[m][n]+ Math.min(op1,op2);
    // }
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] dp=new int[m][n];
        // for(int i=0; i<m; i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // return solve(grid,m-1,n-1,dp);

        dp[0][0]=grid[0][0];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(i==0 && j==0) continue;
                if(i>0 && j>0){
                    dp[i][j]=grid[i][j]+Math.min(dp[i-1][j],dp[i][j-1]);
                }else{
                    if(i>0){
                        dp[i][j]=grid[i][j]+dp[i-1][j];
                    }else{
                        dp[i][j]=grid[i][j]+dp[i][j-1];
                    }
                }
                
            }
        }
        return dp[m-1][n-1];
    }
}