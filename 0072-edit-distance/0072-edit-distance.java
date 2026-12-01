class Solution {
    private int solve(String w1, String w2, int i, int j,int[][] dp){
        if(i<0) return j+1;
        if(j<0) return i+1;

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int ans=0;
        if(w1.charAt(i)==w2.charAt(j)){
            return solve(w1,w2,i-1,j-1,dp);
        }else{
            int insertans=1+solve(w1,w2,i,j-1,dp);
            int deleteans=1+solve(w1,w2,i-1,j,dp);
            int replaseans=1+solve(w1,w2,i-1,j-1,dp);
            ans=Math.min(insertans,Math.min(deleteans,replaseans));
        }
        return dp[i][j]= ans;
    }
    public int minDistance(String word1, String word2) {
        int i=word1.length();
        int j=word2.length();
        int[][] dp=new int[i][j];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }

        return solve(word1,word2,i-1,j-1,dp);
    }
}