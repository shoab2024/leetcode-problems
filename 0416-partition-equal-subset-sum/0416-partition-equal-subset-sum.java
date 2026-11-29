class Solution {
    private boolean solve(int[] nums, int idx, int target, int[][] dp){
        if(target==0) return true;
        if(idx==0) return nums[0]==target;

        if(dp[idx][target]!=-1){
            return dp[idx][target]==1;
        }

        boolean nottack=solve(nums,idx-1,target,dp);

        boolean tack=false;
        if(nums[idx]<=target){
            tack=solve(nums,idx-1,target-nums[idx],dp);
        }

        boolean ans= nottack || tack;

        dp[idx][target]=ans ? 1:0;
        return ans;
    }
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;

        for(int i : nums){
            sum+=i;
        }

        if(sum%2!=0) return false;

        int target=sum/2;

        int[][] dp=new int[n][target+1];
        for(int[] x: dp){
            Arrays.fill(x,-1);
        }

        return solve(nums,n-1,target,dp);
    }
}