class Solution {
    private int solve(int[] nums,int idx, int pre,int[][] dp){
        if(idx<0){
            return 0;
        }

        if(dp[idx][pre]!=-1){
            return dp[idx][pre];
        }

        int nottack=solve(nums,idx-1,pre,dp);
        int tack=0;
        if(pre==nums.length || nums[idx]<nums[pre]){
            tack=1+solve(nums,idx-1,idx,dp);
        }
        return dp[idx][pre]= Math.max(nottack,tack);
    }
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;

        int max=1;

        int[][] dp=new int[n][n+1];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        
        for(int i=n; i>0; i--){
            max=Math.max(max,solve(nums,i-1,i,dp));
        }
        return max;
    }
}