class Solution {
    private int solve(int amount, int[] coins, int idx,int[][] dp){
        if(amount==0) return 1;
        if(idx<0) return 0;

        if(dp[idx][amount]!=-1){
            return dp[idx][amount];
        }

        int tack=0;
        if(coins[idx]<=amount){
            tack=solve(amount-coins[idx],coins,idx,dp);
        } 

        int ntack=solve(amount,coins,idx-1,dp);

        return dp[idx][amount]= tack+ntack;
    }
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(amount,coins,n-1,dp);
    }
}