class Solution {
    private int solve(int[] nums, int idx, int target, int count, int[][] dp){
        if(idx<0){
            if(count==target){
                return 1;
            }else{
                return 0;
            }
        }

        if(dp[idx][1001+count]!=-1){
            return dp[idx][1001+count];
        }

        int add=solve(nums,idx-1,target,count+nums[idx],dp);
        int sub=solve(nums,idx-1,target,count-nums[idx],dp);

        return dp[idx][1001+count]= add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n= nums.length;
        int[][] dp=new int[n][2*1001];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(nums,n-1,target,0,dp);
    }
}