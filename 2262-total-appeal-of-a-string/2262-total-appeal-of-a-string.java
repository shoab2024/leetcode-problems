class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int prev[] = new int[26];
        Arrays.fill(prev,n);
        long ans = 0;
        for(int i=n-1; i>=0; i--) {
            int ch = s.charAt(i)-'a';
            int p = prev[ch];
            long curr = (long)(p-i)*(long)(i+1);
            ans+=curr;
            prev[ch] = i;
        }
        return ans;
    }
}