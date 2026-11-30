class Solution {
    private int solve(int[] coins, int amount, int idx, int[][] dp){
        if(amount==0) return 0;
        if(idx<0) return Integer.MAX_VALUE;

        if(dp[idx][amount]!=-1){
            return dp[idx][amount];
        }

        int tack=Integer.MAX_VALUE;
        if(coins[idx]<=amount){
            int result=solve(coins,amount-coins[idx],idx,dp);
            if(result!=Integer.MAX_VALUE){
                tack=1+result;
            }
        }
        int ntack=solve(coins,amount,idx-1,dp);

        return dp[idx][amount]= Math.min(tack,ntack);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        if(amount==0) return 0;
        if(n==1){
            if(amount%coins[0]!=0){
                return -1;
            }
        }
        int[][] dp=new int[n][amount+1];
        for(int[] i:dp){
            Arrays.fill(i,-1);
        }

        int ans= solve(coins,amount,n-1,dp);
        return ans==Integer.MAX_VALUE ? -1:ans;
    }

}