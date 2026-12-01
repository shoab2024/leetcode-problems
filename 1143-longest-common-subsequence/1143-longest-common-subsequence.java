class Solution {
    private int solve(String t1, String t2,int i, int j,int[][] dp){
        if(j<0 || i<0 ) return 0;

        if(dp[i][j] !=-1){
            return dp[i][j];
        }

        if(t1.charAt(i)==t2.charAt(j)){
            return dp[i][j]= 1+solve(t1,t2,i-1,j-1,dp);
        }

        return dp[i][j]= Math.max(solve(t1,t2,i-1,j,dp),solve(t1,t2,i,j-1,dp));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int i=text1.length();
        int j=text2.length();
        int[][] dp=new int[i][j];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return solve(text1,text2,i-1,j-1,dp);

    }
}