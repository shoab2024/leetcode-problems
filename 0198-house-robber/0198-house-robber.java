class Solution {
    private int solve(int[] nums, int n, int[] dp){
        if(n==0) return 0;
        if(n==1) return nums[0];

        if(dp[n]!=-1){
            return dp[n];
        }

        int op1=nums[n-1]+solve(nums,n-2,dp);
        int op2=solve(nums,n-1,dp);

        return dp[n]= Math.max(op1,op2);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(nums,n,dp);
    }
}