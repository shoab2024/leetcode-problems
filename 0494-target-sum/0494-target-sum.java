class Solution {
    private int solve(int[] nums, int idx, int target, int count){
        if(idx<0){
            if(count==target){
                return 1;
            }else{
                return 0;
            }
        }

        int add=solve(nums,idx-1,target,count+nums[idx]);
        int sub=solve(nums,idx-1,target,count-nums[idx]);

        return add+sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n= nums.length;

        return solve(nums,n-1,target,0);
    }
}