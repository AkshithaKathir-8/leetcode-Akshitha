// Last updated: 12/13/2026, 12:27:18 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int dp[]=new int[gain.length+1];
4        dp[0]=0;
5        int max=0;
6        for(int i=1;i<=gain.length;i++){
7            dp[i]=dp[i-1]+gain[i-1];
8            max=Math.max(dp[i],max);
9        }
10        return max;
11    }
12}